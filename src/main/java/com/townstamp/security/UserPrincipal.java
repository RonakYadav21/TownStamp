package com.townstamp.security;

import com.townstamp.entity.Signup;
import com.townstamp.enums.UserVerificationStatus;

import org.hibernate.Hibernate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class UserPrincipal implements UserDetails {

    private final Signup user;

    public UserPrincipal(Signup user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority("ROLE_"+user.getRole().toUpperCase()));
    }


    @Override
    public String getPassword() {
        return "";
    }


    @Override
    public String getUsername() {
        return user.getMobileNumber();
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

 // ✅ Check if the user is verified
    public boolean isVerified() {
        System.out.println("🔍 Checking user verification for: " + user.getMobileNumber());
        System.out.println("🔍 Current verification status: " + user.getVerificationStatus());
        return user.getVerificationStatus() == UserVerificationStatus.APPROVED;
    }

}



