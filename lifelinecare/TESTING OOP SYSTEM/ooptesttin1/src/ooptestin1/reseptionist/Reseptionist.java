/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ooptestin1.reseptionist;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import ooptestin1.nurse.headinter;


/**
 *
 * @author Home
 */
public class Reseptionist {
    
    public Connection getConnection() {
        Connection conn = null;
        
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lifelinecare", "root", "");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Connection failed: " + e.getMessage());
        }
        return conn;
    
    }
    public void loginReseptionist(String username, String password) {
    if (username.trim().isEmpty() || password.trim().isEmpty()) {//empyt nm fill krnna eka
        JOptionPane.showMessageDialog(null, "Please enter username, and password.");
        return;
    }

    try {
        Connection conn = getConnection();//connection eka
        if (conn == null) return;

        String query = "SELECT * FROM reseptionist WHERE username = ? AND password = ?";//sql statement eka (compare krnava thiynvada kiyala)
        PreparedStatement ps = conn.prepareStatement(query);

        
        ps.setString(1, username.trim());
        ps.setString(2, password.trim());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(null, "Login successful!");
            addwards a1 = new addwards();
            a1.setVisible(true);
            
            
            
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
    public void addwards(String wnum, String npatient , String status) 
    {
        if (wnum.trim().isEmpty() || npatient.trim().isEmpty() || status.trim().isEmpty())
        {
            JOptionPane.showMessageDialog(null, "Please insert data in all fields.");
            return;
        }

        try 
        {
            Connection conn = getConnection();
            if (conn == null) return;

            String query = "INSERT INTO ward (wnum, nomberofpatients,status) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            
            ps.setString(1, wnum.trim());
            ps.setString(2, npatient.trim());
            ps.setString(3, status.trim());

            int result = ps.executeUpdate();
            

            if (result > 0) 
            {
                JOptionPane.showMessageDialog(null, " new ward added ! ");
            }
            ps.close();
            conn.close();

        } 
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(null, "user name mus t be vaild");
        } catch (SQLException e) 
        {
            JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
        }
    }
}
