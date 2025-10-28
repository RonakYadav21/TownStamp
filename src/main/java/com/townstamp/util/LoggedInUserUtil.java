package com.townstamp.util;

import com.townstamp.entity.Signup;
import com.townstamp.entity.Admin;
import com.townstamp.security.UserPrincipal;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class LoggedInUserUtil {

    /**
     * ✅ Returns the currently logged-in Signup user (for tenant schema users)
     */
    public Signup getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return null;
        }

        Object principalObj = auth.getPrincipal();

        if (principalObj instanceof UserPrincipal principal) {
            return principal.getUser(); // Return Signup if available
        }

        return null;
    }

    /**
     * ✅ Returns the currently logged-in Admin (for public schema)
     */
    public Admin getCurrentAdmin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return null;
        }

        Object principalObj = auth.getPrincipal();

        if (principalObj instanceof UserPrincipal principal) {
            return principal.getAdmin(); // Return Admin if available
        }

        return null;
    }

    /**
     * ✅ Returns all roles of the current logged-in user (e.g., ROLE_ADMIN, ROLE_STUDENT)
     */
    public List<String> getCurrentUserRoles() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return List.of();
        }

        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
    }

    /**
     * ✅ Checks if the current user has a specific role.
     */
    public boolean hasRole(String role) {
        return getCurrentUserRoles().contains("ROLE_" + role.toUpperCase());
    }
}
