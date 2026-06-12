/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ooptestin1.nurse;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import ooptestin1.nurse.headinter;
import ooptestin1.patient.spatient;


/**
 *
 * @author Home
 */
public class Headnurse  {
    
    protected Connection getConnection() {
        Connection conn = null;
        
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lifelinecare", "root", "");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Connection failed: " + e.getMessage());
        }
        return conn;
    
    }
    
    public void loginNurse(String username, String password) {
    if (username.trim().isEmpty() || password.trim().isEmpty()) {//empyt nm fill krnna eka
        JOptionPane.showMessageDialog(null, "Please enter username, and password.");
        return;
    }

    try {
        Connection conn = getConnection();//connection eka
        if (conn == null) return;

        String query = "SELECT * FROM headnurse WHERE username = ? AND password = ?";//sql statement eka (compare krnava thiynvada kiyala)
        PreparedStatement ps = conn.prepareStatement(query);

        
        ps.setString(1, username.trim());
        ps.setString(2, password.trim());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(null, "Login successful!");
            String loggedUser = rs.getString("username"); // get username from DB
            headinter s1 = new headinter(loggedUser); // pass it to the constructor
            s1.setVisible(true);
            
            
        } else {
            JOptionPane.showMessageDialog(null, "Login failed: username, or password.");
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
    }
}
    public void addsubnurse(String username, String password , String phonenum) {
        if (username.trim().isEmpty() || password.trim().isEmpty() || phonenum.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please insert data in all fields.");
            return;
        }

        try {
            Connection conn = getConnection();
            if (conn == null) return;

            String query = "INSERT INTO subnurse (username, password , phonenum ) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            
            ps.setString(1, username.trim());
            ps.setString(2, password.trim());
            ps.setString(3, phonenum.trim());
           
     

            int result = ps.executeUpdate();
            

            if (result > 0) {
                JOptionPane.showMessageDialog(null, " new sub nurse added ! "); 
            }
            

            ps.close();
            conn.close();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "user name mus t be vaild");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
        }
    }
     
     
    
}
