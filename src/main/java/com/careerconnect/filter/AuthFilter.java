package com.careerconnect.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {"/student/*", "/recruiter/*", "/admin/*"})
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Optional initialization
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String contextPath = req.getContextPath();
        String requestURI = req.getRequestURI();
        String path = requestURI.substring(contextPath.length());

        HttpSession session = req.getSession(false);
        Integer userId = (session != null) ? (Integer) session.getAttribute("userId") : null;
        String role = (session != null) ? (String) session.getAttribute("role") : null;

        // 1. Check authentication
        if (userId == null || role == null) {
            res.sendRedirect(contextPath + "/login?error=unauthorized");
            return;
        }

        // 2. Prevent browser back-button caching on protected pages
        res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        res.setHeader("Pragma", "no-cache");
        res.setDateHeader("Expires", 0);

        // 3. Role-based checks
        if (path.startsWith("/student/")) {
            if (!"STUDENT".equalsIgnoreCase(role.trim())) {
                res.sendRedirect(contextPath + "/login?error=unauthorized");
                return;
            }
            chain.doFilter(request, response);
            return;
        }

        if (path.startsWith("/recruiter/") || path.startsWith("/admin/")) {
            if ("STUDENT".equalsIgnoreCase(role.trim())) {
                res.sendRedirect(contextPath + "/student/dashboard");
                return;
            }
            if (!"RECRUITER".equalsIgnoreCase(role.trim()) && !"ADMIN".equalsIgnoreCase(role.trim())) {
                res.sendRedirect(contextPath + "/login?error=unauthorized");
                return;
            }
            chain.doFilter(request, response);
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Optional cleanup
    }
}