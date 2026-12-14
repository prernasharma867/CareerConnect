package com.careerconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

import com.careerconnect.model.User;
import com.careerconnect.util.DBConnection;

public class UserDAO {

    private static final String AUTHENTICATE_SQL =
            "SELECT user_id, full_name, email, password_hash, role FROM users WHERE email = ?";

    public User authenticateStudent(String email, String plainPassword) throws SQLException {
        if (email == null || plainPassword == null || email.trim().isEmpty() || plainPassword.isEmpty()) {
            return null;
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(AUTHENTICATE_SQL)) {

            ps.setString(1, email.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int userId = rs.getInt("user_id");
                    String fullName = rs.getString("full_name");
                    String userEmail = rs.getString("email");
                    String storedHash = rs.getString("password_hash");
                    String role = rs.getString("role");

                    if (storedHash == null || storedHash.trim().isEmpty()) {
                        return null;
                    }

                    // Verify role is STUDENT for student login
                    if (role == null || !"STUDENT".equalsIgnoreCase(role.trim())) {
                        return null;
                    }
             
                 
                    // Verify entered password against BCrypt hash
boolean passwordMatches = BCrypt.checkpw(plainPassword, storedHash);
System.out.println("[DEBUG] BCrypt match: " + passwordMatches);

if (passwordMatches) {
    return new User(userId, fullName, userEmail, role.trim().toUpperCase());
}
                }
            }
        }
        return null;
    }
}