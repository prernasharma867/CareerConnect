package com.careerconnect.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() {

        Properties properties = new Properties();

        try (InputStream input = DBConnection.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                throw new RuntimeException("db.properties file not found!");
            }

            properties.load(input);

            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = properties.getProperty("db.url").trim();
            String username = properties.getProperty("db.username").trim();
            String password = properties.getProperty("db.password").trim();

            return DriverManager.getConnection(url, username, password);

        } catch (IOException | ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Database connection failed!", e);
        }
    }
}