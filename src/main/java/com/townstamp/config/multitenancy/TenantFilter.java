package com.townstamp.config.multitenancy;

import com.townstamp.repository.CityRepository;
import com.townstamp.repository.signupRepository;
import com.townstamp.repository.AdminRepository;
import com.townstamp.security.JwtUtil;
import com.townstamp.security.UserPrincipal;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TenantFilter extends OncePerRequestFilter {

    private final signupRepository userRepository;
    private final AdminRepository adminRepository;
    private final JwtUtil jwtService;
    private final CityRepository cityRepository;

    public TenantFilter(signupRepository userRepository,
                        AdminRepository adminRepository,
                        JwtUtil jwtService,
                        CityRepository cityRepository) {
        this.userRepository = userRepository;
        this.adminRepository = adminRepository;
        this.jwtService = jwtService;
        this.cityRepository = cityRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String tenantIdParam = request.getHeader("X-Tenant-ID");
        String authHeader = request.getHeader("Authorization");

        try {
            // 🟢 Step 1: Determine tenant context
            if (tenantIdParam != null) {
                Long tenantId = Long.parseLong(tenantIdParam);
                String tenantSchema = "schema_" + cityRepository.findById(tenantId)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid tenant ID"))
                        .getCityName()
                        .toLowerCase();
                TenantContext.setTenant(tenantSchema);
            } else {
                TenantContext.setTenant("public"); // default for admin or global endpoints
            }

//            // 🟢 Step 2: Skip tenant/auth checks for public endpoints (e.g., login, signup)
//            String uri = request.getRequestURI();
//            if (uri.startsWith("/auth") || uri.startsWith("/public") || uri.startsWith("/docs")) {
//                filterChain.doFilter(request, response);
//                return;
//            }

            // 🟢 Step 3: Validate JWT if present
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String jwt = authHeader.substring(7);
                String mobileNumber = jwtService.extractMobileNumber(jwt);

                if (mobileNumber != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                    if (tenantIdParam != null) {
                        // 🟩 Case 1: Tenant header present → use tenant schema signup table
                        var userOpt = userRepository.findByMobileNumber(mobileNumber);
                        if (userOpt.isPresent() && jwtService.isTokenValid(jwt, mobileNumber)) {
                            UserPrincipal userDetails = new UserPrincipal(userOpt.get());
                            setAuthentication(userDetails, request);
                        }
                    } else {
                        // 🟦 Case 2: No tenant header → use admin table from public schema
                        var adminOpt = adminRepository.findByPhoneNo(mobileNumber);
                        if (adminOpt.isPresent() && jwtService.isTokenValid(jwt, mobileNumber)) {
                            UserPrincipal adminDetails = new UserPrincipal(adminOpt.get());
                            setAuthentication(adminDetails, request);
                        }
                    }
                }
            }

            // 🟢 Step 4: Continue the filter chain
            filterChain.doFilter(request, response);

        } finally {
            TenantContext.clear(); // always clean up tenant context
        }
    }

    private void setAuthentication(UserPrincipal userDetails, HttpServletRequest request) {
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authToken);
    }
}
