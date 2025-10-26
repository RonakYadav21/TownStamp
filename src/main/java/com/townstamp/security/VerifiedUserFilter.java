//package com.townstamp.security;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.security.authentication.AnonymousAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//public class VerifiedUserFilter extends OncePerRequestFilter {
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    FilterChain filterChain)
//            throws ServletException, IOException {
//
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        // Skip public endpoints
//        String path = request.getRequestURI();
//        if (path.startsWith("/auth") || path.startsWith("/swagger") || path.startsWith("/public")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        UserPrincipal principal = (UserPrincipal) auth.getPrincipal();
//
//        // Block unverified users
//        if (!principal.isVerified()) {
//            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
//            response.getWriter().write("User is not verified by admin");
//            return;
//        }
//
//        filterChain.doFilter(request, response);
//    }
//}
