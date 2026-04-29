package com.santosh.jdbc;

import java.sql.*;

public class JdbcConnect {
    private static final String URL = "jdbc:mysql://localhost:3306/college";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";

    public static void main(String[] args) {

        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Connection Establish and Step 3: Query
            String query = "SELECT * FROM student";

            try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
                 Statement st = con.createStatement();
                 ResultSet resultSet = st.executeQuery(query)) {

                while (resultSet.next()) {
                    System.out.println(
                            resultSet.getInt("Student_id") + " "
                                    + resultSet.getString("Student_name") + " "
                                    + resultSet.getString("Course_id")
                    );
                }
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC driver was not found. Add the connector JAR to the classpath.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


