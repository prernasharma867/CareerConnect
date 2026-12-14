package com.careerconnect.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/student/dashboard")
public class StudentDashboardServlet extends HttpServlet {

    private static final String DASHBOARD_JSP = "/WEB-INF/views/student/dashboard.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login?error=unauthorized");
            return;
        }

        request.setAttribute("fullName", session.getAttribute("fullName"));
        request.setAttribute("email", session.getAttribute("email"));
        request.setAttribute("role", session.getAttribute("role"));

        request.getRequestDispatcher(DASHBOARD_JSP).forward(request, response);
    }
}