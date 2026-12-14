package com.careerconnect.controller;

import com.careerconnect.dao.UserDAO;
import com.careerconnect.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final String LOGIN_JSP = "/WEB-INF/views/student/login.jsp";
    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        this.userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession existingSession = request.getSession(false);
        if (existingSession != null && existingSession.getAttribute("userId") != null) {
            String role = (String) existingSession.getAttribute("role");
            if ("STUDENT".equalsIgnoreCase(role)) {
                response.sendRedirect(request.getContextPath() + "/student/dashboard");
                return;
            }
        }
        request.getRequestDispatcher(LOGIN_JSP).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String trimmedEmail = (email != null) ? email.trim() : "";
        String trimmedPassword = (password != null) ? password.trim() : "";

        if (trimmedEmail.isEmpty() || trimmedPassword.isEmpty()) {
            request.setAttribute("errorMessage", "Email and password are both required.");
            request.setAttribute("enteredEmail", trimmedEmail);
            request.getRequestDispatcher(LOGIN_JSP).forward(request, response);
            return;
        }

        try {
            User authenticatedUser = userDAO.authenticateStudent(trimmedEmail, trimmedPassword);

            if (authenticatedUser != null) {
                HttpSession oldSession = request.getSession(false);
                if (oldSession != null) {
                    oldSession.invalidate();
                }

                HttpSession session = request.getSession(true);
                session.setAttribute("userId", authenticatedUser.getUserId());
                session.setAttribute("fullName", authenticatedUser.getFullName());
                session.setAttribute("email", authenticatedUser.getEmail());
                session.setAttribute("role", authenticatedUser.getRole());
                session.setMaxInactiveInterval(30 * 60); // 30 minutes

                response.sendRedirect(request.getContextPath() + "/student/dashboard");
            } else {
                request.setAttribute("errorMessage", "Invalid email or password.");
                request.setAttribute("enteredEmail", trimmedEmail);
                request.getRequestDispatcher(LOGIN_JSP).forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error occurred while logging in. Please try again.");
            request.setAttribute("enteredEmail", trimmedEmail);
            request.getRequestDispatcher(LOGIN_JSP).forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Unexpected error occurred. Please try again.");
            request.setAttribute("enteredEmail", trimmedEmail);
            request.getRequestDispatcher(LOGIN_JSP).forward(request, response);
        }
    }
}