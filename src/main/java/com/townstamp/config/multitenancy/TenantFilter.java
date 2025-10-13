package com.townstamp.config.multitenancy;

import com.townstamp.entity.CityRegistry;
import com.townstamp.repository.CityRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class TenantFilter extends OncePerRequestFilter {

    private final CityRepository cityRepository;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        try {
            String tenantIdParam = request.getHeader("X-Tenant-ID");

            if (tenantIdParam != null && !tenantIdParam.isBlank()) {
                Long tenantId = Long.parseLong(tenantIdParam);

                // Lookup the city using tenantId
                CityRegistry city = cityRepository.findById(tenantId)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid tenant ID"));

                // Build schema name from city name
                String tenantSchema = "schema_" + city.getCityName().toLowerCase();

                // Set tenant in context
                TenantContext.setTenant(tenantSchema);
                log.info("🧩 TenantFilter: active tenant = {}", tenantSchema);
            }

            filterChain.doFilter(request, response);

        } finally {
            // Clean up after request
            TenantContext.clear();
        }
    }
}
