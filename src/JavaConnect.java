/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.JOptionPane;

public class JavaConnect {
    Connection conn;
    public static Connection ConnecrDb(){
        try
        {
         Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Database URL
            String url = "jdbc:mysql://localhost:3306/emaan";
            
            // Database credentials
            String username = "root";  
            String password = "emaan20041995$HE";  
            
            // Establish the connection
            Connection conn = DriverManager.getConnection(url, username, password);
            
            // Return the connection
            return conn;
        }
        catch(Exception e){
          JOptionPane.showMessageDialog(null, e);
          return null;
        }
    }
}
