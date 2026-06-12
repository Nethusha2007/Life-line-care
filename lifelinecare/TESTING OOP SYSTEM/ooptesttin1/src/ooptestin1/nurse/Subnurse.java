/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ooptestin1.nurse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Subnurse extends Headnurse{
    
    @Override
    public void loginNurse(String username, String password) {
    if (username.trim().isEmpty() || password.trim().isEmpty()) {//empyt nm fill krnna eka
        JOptionPane.showMessageDialog(null, "Please enter username, and password.");
        return;
    }

    try {
        Connection conn = getConnection();//connection eka
        if (conn == null) return;

        String query = "SELECT * FROM subnurse WHERE username = ? AND password = ?";//sql statement eka (compare krnava thiynvada kiyala)
        PreparedStatement ps = conn.prepareStatement(query);

        
        ps.setString(1, username.trim());
        ps.setString(2, password.trim());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(null, "Login successful!");
            subinter s1 = new subinter();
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
    
}
