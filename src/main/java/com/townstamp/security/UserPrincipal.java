package com.townstamp.security;

import com.townstamp.entity.Admin;
import com.townstamp.entity.Signup;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class UserPrincipal implements UserDetails {

    private final Signup user;
    private final Admin admin;

    // Constructor for tenant user
    public UserPrincipal(Signup signup) {
        this.user = signup;
        this.admin = null;
    }

    // Constructor for admin (public schema)
    public UserPrincipal(Admin admin) {
        this.admin = admin;
        this.user = null;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        String role = null;

        if (user != null && user.getRole() != null) {
            role = user.getRole();
        } else if (admin != null && admin.getRole() != null) {
            // ✅ convert enum to String
            role = admin.getRole().name();
        }

        if (role == null || role.isBlank()) {
            return Collections.emptySet();
        }

        String roleName = role.toUpperCase().startsWith("ROLE_")
                ? role.toUpperCase()
                : "ROLE_" + role.toUpperCase();

        return Collections.singleton(new SimpleGrantedAuthority(roleName));
    }

    @Override
    public String getPassword() {
        return "";
    }

    @Override
    public String getUsername() {
        if (user != null) {
            return user.getMobileNumber();
        } else if (admin != null) {
            return admin.getPhoneNo();
        }
        return null;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public Signup getUser() {
        return user;
    }

    public Admin getAdmin() {
        return admin;
    }
}
