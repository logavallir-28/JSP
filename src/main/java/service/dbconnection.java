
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

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Database connection error");
            e.printStackTrace();
        }

        return conn;
    }

    public static void main(String[] args) {

        dbconnection db = new dbconnection();

        System.out.println(db.Dbconnection());
    }
}
