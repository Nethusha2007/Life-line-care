package ooptestin1.admin;

import java.sql.*;
import javax.swing.*;

class classes
{
    alogin a1 = new alogin();
    dadmin a2 = new dadmin();
    avDoctor a3 = new avDoctor();
    avNurse a4 = new avNurse();
    avPatient a5 = new avPatient();
    avWard a6 = new avWard();
    addDoctor a7 = new addDoctor();
    addResiptionist a8 = new addResiptionist();
}

public class Admin extends classes
{
    // Get database connection
    public Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lifelinecare", "root", "");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Connection failed: " + e.getMessage());
        }
        return conn;
    }
    
    public void loginUser(String username, String password) {
    if (username.trim().isEmpty() || password.trim().isEmpty()) {//empyt nm fill krnna eka
        JOptionPane.showMessageDialog(null, "Please username, and password.");
        return;
    }

    try {
        Connection conn = getConnection();//connection eka
        if (conn == null) return;

        String query = "SELECT * FROM admin WHERE username = ? AND password = ?";//sql statement eka (compare krnava thiynvada kiyala)
        PreparedStatement ps = conn.prepareStatement(query);

      
        ps.setString(1, username.trim());
        ps.setString(2, password.trim());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(null, "Addmin Logged !");
            a2.setVisible(true);
            
            
            
        } else {
            JOptionPane.showMessageDialog(null, "Login failed: username or password.");
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
    }
    a1.dispose();
    }
    
    public void addDoctor(String username, String password, String name, String sin, String charge) {
        if (username.trim().isEmpty() || password.trim().isEmpty() || name.trim().isEmpty() || sin.trim().isEmpty() || charge.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please insert data in all fields.");
            return;
        }

        try {
            Connection conn = getConnection();
            if (conn == null) return;

            String query = "INSERT INTO doctor (username, password , name , specialin , charge ) VALUES (?, ?, ? , ? , ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            
            ps.setString(1, username.trim());
            ps.setString(2, password.trim());
            ps.setString(3, name.trim());
            ps.setString(4, sin.trim());
            ps.setString(5, charge.trim());

            int result = ps.executeUpdate();
            
            if (result > 0) {
                JOptionPane.showMessageDialog(null, username +" " +  "Doctor added");
            }
            

            ps.close();
            conn.close();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "user name mus t be vaild");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
        }
    }
    
    public void addReseptionist(String username, String password , String phonenum) {
        if (username.trim().isEmpty() || password.trim().isEmpty() || phonenum.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please insert data in all fields.");
            return;
        }

        try {
            Connection conn = getConnection();
            if (conn == null) return;

            String query = "INSERT INTO reseptionist (username, password , phonenum ) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            
            ps.setString(1, username.trim());
            ps.setString(2, password.trim());
            ps.setString(3, phonenum.trim());

            int result = ps.executeUpdate();
            

            if (result > 0) {
                JOptionPane.showMessageDialog(null, " new reseptionist added ! ");
         
               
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




