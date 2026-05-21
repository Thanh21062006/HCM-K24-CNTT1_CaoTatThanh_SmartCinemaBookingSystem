package com.example.hcmk24cntt1_caotatthanh.config;

import com.example.hcmk24cntt1_caotatthanh.entity.Role;
import com.example.hcmk24cntt1_caotatthanh.util.SessionUser;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI();
        SessionUser user = (SessionUser) request.getSession().getAttribute("currentUser");
        if (path.startsWith("/admin")) {
            return requireRole(response, user, Role.ADMIN);
        }
        if (path.startsWith("/staff")) {
            return requireRole(response, user, Role.STAFF);
        }
        if (path.startsWith("/customer") || path.startsWith("/booking") || path.startsWith("/profile")) {
            if (user == null) {
                response.sendRedirect("/login");
                return false;
            }
        }
        return true;
    }

    private boolean requireRole(HttpServletResponse response, SessionUser user, Role role) throws Exception {
        if (user == null) {
            response.sendRedirect("/login");
            return false;
        }
        if (user.role() != role) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }
        return true;
    }
}
