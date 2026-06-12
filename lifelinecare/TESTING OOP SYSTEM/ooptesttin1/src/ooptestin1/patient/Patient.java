/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ooptestin1.patient;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;


public class Patient {
    public Connection getConnection() {
        Connection conn = null;
        
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lifelinecare", "root", "");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Connection failed: " + e.getMessage());
        }
        return conn;
    
    }
           //signup of patient
    public void uploadUser(String username, String password , String phonenum) {
        if (username.trim().isEmpty() || password.trim().isEmpty() || phonenum.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please insert data in all fields.");
            return;
        }

        try {
            Connection conn = getConnection();
            if (conn == null) return;

            String query = "INSERT INTO patient (username, password , phonenum ) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            
            ps.setString(1, username.trim());
            ps.setString(2, password.trim());
            ps.setString(3, phonenum.trim());

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(null, "sign up successfully.");
                spatient p1 = new spatient(username);
               
                p1.setVisible(true);
                
               
            }
            

            ps.close();
            conn.close();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "user name mus t be vaild");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
        }
    }
    //login of patient
    public void loginUser(String username, String password) {
    if (username.trim().isEmpty() || password.trim().isEmpty()) {//empyt nm fill krnna eka
        JOptionPane.showMessageDialog(null, "Please enter username, and password.");
        return;
    }

    try {
        Connection conn = getConnection();//connection eka
        if (conn == null) return;

        String query = "SELECT * FROM patient WHERE username = ? AND password = ?";//sql statement eka (compare krnava thiynvada kiyala)
        PreparedStatement ps = conn.prepareStatement(query);

        
        ps.setString(1, username.trim());
        ps.setString(2, password.trim());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(null, "Login successful!");
            String loggedUser = rs.getString("username"); 
            spatient s1 = new spatient(loggedUser); 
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
    //get the docotrs name for combobox
   public void fillCombo(JComboBox comboBox) {
    Connection conn = getConnection(); 
    
    ResultSet rs = null;
    PreparedStatement pst = null;

    try {
        String sql = "SELECT name FROM doctor";
        pst = conn.prepareStatement(sql);
        rs = pst.executeQuery();

        while (rs.next()) {
            String name = rs.getString("name");
            comboBox.addItem(name);
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    } finally {
        try {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (conn != null) conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
   
   public void fillComboward(JComboBox comboBox) {
    Connection conn = getConnection(); 
    
    ResultSet rs = null;
    PreparedStatement pst = null;

    try {
        String sql = "SELECT wnum FROM ward";
        pst = conn.prepareStatement(sql);
        rs = pst.executeQuery();

        while (rs.next()) {
            String name = rs.getString("wnum");
            comboBox.addItem(name);
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    } finally {
        try {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (conn != null) conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
   public double calculateFinalBill(String doctorName) {
        double doctorCharge = 0.0;
        double finalBill = 0.0;

        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lifelinecare", "root", "");
            String query = "SELECT charge FROM doctor WHERE name = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, doctorName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                doctorCharge = rs.getDouble("charge");
                double tax = doctorCharge * 0.1;     
                double profit = doctorCharge * 0.2;  
                finalBill = doctorCharge + tax + profit;
            } else {
                JOptionPane.showMessageDialog(null, "Doctor not found in database.");
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }

        return finalBill;
    }
}
   

    






