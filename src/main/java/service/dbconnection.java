package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbconnection {

    String url = "jdbc:mysql://localhost:3306/staffmanagement";
    String username = "root";
    String password = "Loga@28042005";

    public Connection Dbconnection() {

        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully");

        } catch (SQLException e) {
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return conn;
    }

    public static void main(String[] args) {

        dbconnection Dbconnection = new dbconnection();

        System.out.println(Dbconnection.Dbconnection());
    }
}

