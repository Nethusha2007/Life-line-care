package ooptestin1.doctor;


import java.sql.*;
import javax.swing.*;
import ooptestin1.patient.payment;

class classes 
{
    dpatient d3 = new dpatient();
    
    dlogin d1 = new dlogin();
    
    
    public void visibleD3()
    {
        d3.setVisible(true);
    }
}
public class Doctor extends classes { //inheritance
    

    // Data base connection
    public Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lifelinecare", "root", "");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Connection failed: " + e.getMessage());
        }
        return conn;
    }
    
    //doctor loging
public void loginUser(String username, String password) {
    if (username.trim().isEmpty() || password.trim().isEmpty()) {//empyt nm fill krnna eka
        JOptionPane.showMessageDialog(null, "Please enter username, and password.");
        return;
    }

    try {
        Connection conn = getConnection();//connection eka
        if (conn == null) return;

        String query = "SELECT * FROM doctor WHERE username = ? AND password = ?";//sql statement eka compare 
        PreparedStatement ps = conn.prepareStatement(query);

      
        ps.setString(1, username.trim());
        ps.setString(2, password.trim());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            JOptionPane.showMessageDialog(null, "Login successful!");
            //setting lable to name
            String loggedInUser = rs.getString("username"); // get username from database
            //passing paramiters from doctor to dslect
            dselect d2 = new dselect(loggedInUser);
     
            d2.setVisible(true);
            d1.dispose();  
            
        } 
        else
        {
            JOptionPane.showMessageDialog(null, "Login failed: username or password.");
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (SQLException e) 
        //Error ekk nisa ain kara
    {
        JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
    }
    d1.dispose();
    }
public void addAppoinment(String name, String age, String illness, String phonenum)
{
    //checjin is any filed is emptyyy
    if (name.trim().isEmpty() || age.trim().isEmpty() || illness.trim().isEmpty() || phonenum.trim().isEmpty()) 
    {
        JOptionPane.showMessageDialog(null, "Please fill the details first");
        return;
    }
    //inserting data to appoinment
    try
    {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lifelinecare", "root", "");
        if (conn == null) return;

        String query = "INSERT INTO appoinment (Name, Age, Illness, Phonenum) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, name.trim());
        ps.setString(2, age.trim());
        ps.setString(3, illness.trim());
        ps.setString(4, phonenum.trim());

        int result = ps.executeUpdate();

        if (result > 0) 
        {
            JOptionPane.showMessageDialog(null, "Appointment success");
            
            
            
        }

        ps.close();
        conn.close();

        } 
    catch (SQLException e) 
    {
        JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
    }
}
public void addHeadNurse(String username, String password , String phonenum) {
    if (username.trim().isEmpty() || password.trim().isEmpty() || phonenum.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please fill the details first");
        return;
    }

    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lifelinecare", "root", "");
        if (conn == null) return;

        String query = "INSERT INTO headnurse (username , password , phonenum) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, username.trim());
        ps.setString(2, password.trim());
        ps.setString(3, phonenum.trim());
        

        int result = ps.executeUpdate();

        if (result > 0) {
            JOptionPane.showMessageDialog(null, "Head Nurse add");
        }

        ps.close();
        conn.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
    }
}
    
   
}


    