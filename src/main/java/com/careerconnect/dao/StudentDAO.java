package com.careerconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.mindrot.jbcrypt.BCrypt;

import com.careerconnect.util.DBConnection;

public class StudentDAO {

    private static final Logger LOGGER =
            Logger.getLogger(StudentDAO.class.getName());

    public boolean registerStudent(
            String fullName,
            String email,
            String password,
            String college,
            String degree,
            String branch,
            int graduationYear,
            String skills,
            String phone) {

        String userSql =
                "INSERT INTO users "
                + "(full_name, email, password_hash, role) "
                + "VALUES (?, ?, ?, ?)";

        String studentSql =
                "INSERT INTO student_profiles "
                + "(user_id, college, degree, branch, "
                + "graduation_year, skills, phone) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                String hashedPassword =
                        BCrypt.hashpw(password, BCrypt.gensalt());

                int userId;

                try (PreparedStatement userStatement =
                        connection.prepareStatement(
                                userSql,
                                Statement.RETURN_GENERATED_KEYS)) {

                    userStatement.setString(1, fullName);
                    userStatement.setString(2, email);
                    userStatement.setString(3, hashedPassword);
                    userStatement.setString(4, "STUDENT");

                    userStatement.executeUpdate();

                    try (ResultSet keys =
                            userStatement.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new SQLException(
                                    "User ID was not generated."
                            );
                        }

                        userId = keys.getInt(1);
                    }
                }

                try (PreparedStatement studentStatement =
                        connection.prepareStatement(studentSql)) {

                    studentStatement.setInt(1, userId);
                    studentStatement.setString(2, college);
                    studentStatement.setString(3, degree);
                    studentStatement.setString(4, branch);
                    studentStatement.setInt(5, graduationYear);
                    studentStatement.setString(6, skills);
                    studentStatement.setString(7, phone);

                    studentStatement.executeUpdate();
                }

                connection.commit();

                LOGGER.info("Student registered successfully: " + email);

                return true;

            } catch (Exception e) {

                e.printStackTrace();

                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                    LOGGER.log(
                            Level.SEVERE,
                            "Transaction rollback failed.",
                            rollbackError
                    );
                }

                LOGGER.log(
                        Level.SEVERE,
                        "Registration transaction failed for: " + email,
                        e
                );

                return false;
            }

        } catch (Exception e) {

            e.printStackTrace();

            LOGGER.log(
                    Level.SEVERE,
                    "Database connection or registration failed.",
                    e
            );

            return false;
        }
    }
}