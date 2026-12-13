


package com.careerconnect.controller;

import java.io.IOException;

import com.careerconnect.dao.StudentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
            "/WEB-INF/views/student/register.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String college = request.getParameter("college");
        String degree = request.getParameter("degree");
        String branch = request.getParameter("branch");
        String graduationYear = request.getParameter("graduationYear");
        String skills = request.getParameter("skills");
        String phone = request.getParameter("phone");

        response.setContentType("text/html;charset=UTF-8");

        try {
            int year = Integer.parseInt(graduationYear);

            StudentDAO studentDAO = new StudentDAO();

            boolean registered = studentDAO.registerStudent(
                fullName,
                email,
                password,
                college,
                degree,
                branch,
                year,
                skills,
                phone
            );

            if (registered) {
                response.getWriter().println(
                    "<h2>Registration Successful!</h2>"
                );
            } else {
                response.getWriter().println(
                    "<h2>Registration Failed. Please try again.</h2>"
                );
            }

        } catch (NumberFormatException e) {
            response.getWriter().println(
                "<h2>Invalid graduation year!</h2>"
            );
        }
    }
}
