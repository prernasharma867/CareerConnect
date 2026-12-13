
package com.careerconnect;

import java.sql.Connection;

import com.careerconnect.util.DBConnection;

public class TestDB {

    public static void main(String[] args) {

        try {
            Connection connection = DBConnection.getConnection();

            if (connection != null) {
                System.out.println("Database Connected Successfully!");
                System.out.println("Database: " +
                        connection.getCatalog());

                connection.close();
            }

        } catch (Exception e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }
    }
}
