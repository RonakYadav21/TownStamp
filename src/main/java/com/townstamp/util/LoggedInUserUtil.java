package com.townstamp.util;

import com.townstamp.entity.Signup;
import com.townstamp.enums.UserVerificationStatus;
//import com.townstamp.security.UserPrincipal;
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

    public Signup getCurrentUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ((UserPrincipal) auth.getPrincipal()).getUser();
    }

    public List<String> getCurrentUserRoles() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return List.of(); // or throw an exception
        }

        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
    }

    public boolean hasRole(String role) {
        return getCurrentUserRoles().contains("ROLE_" + role);
    }
    public boolean isVerified() {
        Signup user = getCurrentUser();
        return user.getVerificationStatus() == UserVerificationStatus.APPROVED;
    }

    public void checkVerified() {
        if (!isVerified()) {
            throw new IllegalStateException("User is not verified");
        }
    }
}

