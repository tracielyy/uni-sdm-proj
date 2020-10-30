package utils;

import java.sql.*;

public class ConnectionUtil {

    /* change the names "HERE" to your own MYSQL relevant */
    /*from HERE*/
    private static String sqlUser = "root", sqlPw = "Line@123";
    private static String dbName = "sdmdb";  // database name
    /* to HERE*/
    
    private static String dbURL = "jdbc:mysql://localhost:3306/" + dbName + "?serverTimeZone=UTC&useSSL=false";
    private static String driverName = "com.mysql.jdbc.Driver";
    private static Connection dbCon = null;
    Connection conn = null;

    public static Connection connectdb() {
        try {
            Class.forName(driverName);
            try {
                dbCon = DriverManager.getConnection(dbURL, sqlUser, sqlPw);
                System.out.println("Successfully established database connection");

            } catch (SQLException ex) {
                System.out.println("Failed to create database connection");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found");
        }
        return dbCon;
    }
    
    
}
