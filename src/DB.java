/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author haidy
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    
   
    public static Connection getConnection() {
        Connection con = null;
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
           
            String url = "jdbc:mysql://localhost:3306/College?useSSL=false&serverTimezone=UTC";
            String user = "root"; 
            String pass = "ha112020@112006"; 
            
          
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected Successfully!");
            return con;
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
        return null;
    }
}