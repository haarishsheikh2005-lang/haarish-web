
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author haari
 */
public class Database {
   
    private static final String DATABASE = "cocktail_db";
    private static final String DBURL = "jdbc:mysql://localhost/" + DATABASE;
    private static final String DBUSER = "root";
    private static final String DBPASS = "1234";

    public static Connection connectDb() {
        Connection con = null;
        try {
            //Driver Registration
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(DBURL, DBUSER, DBPASS);
            System.out.println("Connention Successfull");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e.getMessage());
        }
        return con;
    }

    public static void main(String[] args) {

        Database.connectDb();
    }
    
    
    
}

