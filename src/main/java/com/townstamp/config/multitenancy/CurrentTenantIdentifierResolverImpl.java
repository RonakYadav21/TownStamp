package com.townstamp.config.multitenancy;

import lombok.extern.slf4j.Slf4j;
import org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CurrentTenantIdentifierResolverImpl implements CurrentTenantIdentifierResolver<String>{

    private static final String DEFAULT_TENANT = "public"; // Default schema

    @Override
    public String resolveCurrentTenantIdentifier() {
        String tenant = TenantContext.getTenant();
        log.info("CurrentTenantIdentifierResolverImpl: Resolving tenant as {}", tenant);
        return (tenant != null) ? tenant : DEFAULT_TENANT;
    }
    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}

