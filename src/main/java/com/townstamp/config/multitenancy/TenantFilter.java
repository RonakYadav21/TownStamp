package com.townstamp.config.multitenancy;

import com.townstamp.repository.CityRepository;
import com.townstamp.security.JwtUtil;
import com.townstamp.security.UserPrincipal;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import com.townstamp.repository.signupRepository;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
@Component
public class TenantFilter extends OncePerRequestFilter {

    private final signupRepository userRepository;
    private final JwtUtil jwtService;
    private final CityRepository cityRepository;

    public TenantFilter(signupRepository userRepository, JwtUtil jwtService, CityRepository cityRepository) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.cityRepository = cityRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 1️⃣ Set tenant first
        String tenantIdParam = request.getHeader("X-Tenant-ID");
        if (tenantIdParam != null) {
            Long tenantId = Long.parseLong(tenantIdParam);
            String tenantSchema = "schema_" + cityRepository.findById(tenantId)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid tenant ID"))
                    .getCityName().toLowerCase();
            TenantContext.setTenant(tenantSchema);
        }

        try {
            final String authHeader = request.getHeader("Authorization");
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String jwt = authHeader.substring(7);
                String mobileNumber = jwtService.extractMobileNumber(jwt);

                if (mobileNumber != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                    var userOpt = userRepository.findByMobileNumber(mobileNumber);
                    if (userOpt.isPresent() && jwtService.isTokenValid(jwt, mobileNumber)) {
                        UserPrincipal userDetails = new UserPrincipal(userOpt.get());

                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        userDetails,
                                        null,
                                        userDetails.getAuthorities() // <-- ensures @PreAuthorize works
                                );
                        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }
                }
            }

            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear(); // clean up after request
        }
    }
}
