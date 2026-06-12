/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ooptestin1.patient;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class payment extends javax.swing.JFrame {
    String name, age, illness, phonenum;
    public payment()
    {
        initComponents();
    }
    
    
    public payment(String name, String age, String illness, String phonenum) {
        initComponents();
        this.name = name;
        this.age = age;
        this.illness = illness;
        this.phonenum = phonenum;

       
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"NAME", "SPECIAL IN", "CHARGE"});
        tbdoc.setModel(model);

        // Fill combo box with doctor names
        Patient p1 = new Patient();
        p1.fillComboward(cbward);
        p1.fillCombo(cbdoctor);

        // Combox doctor load to tb
        cbdoctor.addActionListener((ActionEvent evt) -> {
            String selectedDoctor = (String) cbdoctor.getSelectedItem();
            loadDoctorDetailsToTable(selectedDoctor);
        });
    }
    
     private void loadDoctorDetailsToTable(String doctorName) {
        DefaultTableModel model = (DefaultTableModel) tbdoc.getModel();
        model.setRowCount(0); // Clear existing rows

        try {
            Connection conn = getConnection();
            String query = "SELECT name, specialin, charge FROM doctor WHERE name = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, doctorName);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                String special = rs.getString("specialin");
                double charge = rs.getDouble("charge");

                model.addRow(new Object[]{name, special, charge});
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
     private Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/lifelinecare", // your DB URL
                "root", // your username
                ""  // your password
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Connection Error: " + e.getMessage());
        }
        return conn;
    }


         
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblselectdoctor = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cbdoctor = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbdoc = new javax.swing.JTable();
        jpredright = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnclose1 = new javax.swing.JButton();
        txtnumber = new javax.swing.JTextField();
        lblusername = new javax.swing.JLabel();
        txtname = new javax.swing.JTextField();
        lblusername1 = new javax.swing.JLabel();
        txted = new javax.swing.JTextField();
        lblusername2 = new javax.swing.JLabel();
        txtcvv = new javax.swing.JTextField();
        lblusername3 = new javax.swing.JLabel();
        btnclose = new javax.swing.JButton();
        btnconfirm = new javax.swing.JButton();
        cbward = new javax.swing.JComboBox<>();
        blncancle = new javax.swing.JButton();
        btnclose3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        lblselectdoctor.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblselectdoctor.setForeground(new java.awt.Color(51, 51, 51));
        lblselectdoctor.setText("SELECT A DOCTOR");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/DOCA (1).png"))); // NOI18N

        cbdoctor.setName(""); // NOI18N
        cbdoctor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cbdoctorMouseClicked(evt);
            }
        });
        cbdoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbdoctorActionPerformed(evt);
            }
        });

        tbdoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null}
            },
            new String [] {
                "NAME", "SPECIALIN", "CHARGE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbdoc.setRowHeight(180);
        tbdoc.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setViewportView(tbdoc);

        jpredright.setBackground(new java.awt.Color(153, 153, 255));
        jpredright.setPreferredSize(new java.awt.Dimension(321, 460));

        jLabel2.setFont(new java.awt.Font("Impact", 0, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(234, 234, 234));
        jLabel2.setText("MAKE PAYMENT");

        btnclose1.setBackground(new java.awt.Color(255, 51, 51));
        btnclose1.setForeground(new java.awt.Color(255, 255, 255));
        btnclose1.setText("x");
        btnclose1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        btnclose1.setBorderPainted(false);
        btnclose1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnclose1ActionPerformed(evt);
            }
        });

        txtnumber.setBackground(new java.awt.Color(249, 249, 249));
        txtnumber.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtnumber.setForeground(new java.awt.Color(51, 51, 51));
        txtnumber.setText("     ");
        txtnumber.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));

        lblusername.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername.setForeground(new java.awt.Color(255, 255, 255));
        lblusername.setText("CARD NUMBER");

        txtname.setBackground(new java.awt.Color(249, 249, 249));
        txtname.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtname.setForeground(new java.awt.Color(51, 51, 51));
        txtname.setText("     ");
        txtname.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));

        lblusername1.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername1.setForeground(new java.awt.Color(255, 255, 255));
        lblusername1.setText("CARD HOLDER NAME");

        txted.setBackground(new java.awt.Color(249, 249, 249));
        txted.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txted.setForeground(new java.awt.Color(51, 51, 51));
        txted.setText("     ");
        txted.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));

        lblusername2.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername2.setForeground(new java.awt.Color(255, 255, 255));
        lblusername2.setText("EXPIRE DATE");

        txtcvv.setBackground(new java.awt.Color(249, 249, 249));
        txtcvv.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtcvv.setForeground(new java.awt.Color(51, 51, 51));
        txtcvv.setText("     ");
        txtcvv.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));

        lblusername3.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername3.setForeground(new java.awt.Color(255, 255, 255));
        lblusername3.setText("CVV");

        btnclose.setBackground(new java.awt.Color(255, 51, 51));
        btnclose.setForeground(new java.awt.Color(255, 255, 255));
        btnclose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Screenshot 2025-06-13 142932.png"))); // NOI18N
        btnclose.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        btnclose.setBorderPainted(false);

        javax.swing.GroupLayout jpredrightLayout = new javax.swing.GroupLayout(jpredright);
        jpredright.setLayout(jpredrightLayout);
        jpredrightLayout.setHorizontalGroup(
            jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpredrightLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel2)
                .addGap(53, 53, 53)
                .addComponent(btnclose)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnclose1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jpredrightLayout.createSequentialGroup()
                .addGap(464, 464, 464)
                .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpredrightLayout.createSequentialGroup()
                        .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblusername2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txted, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblusername3)
                            .addComponent(txtcvv, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jpredrightLayout.createSequentialGroup()
                        .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblusername)
                            .addComponent(txtnumber, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblusername1)
                            .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(74, 74, 74)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(291, 291, 291))
        );
        jpredrightLayout.setVerticalGroup(
            jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpredrightLayout.createSequentialGroup()
                .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpredrightLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnclose1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblusername, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpredrightLayout.createSequentialGroup()
                        .addComponent(txtnumber, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblusername1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(1, 1, 1)
                        .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblusername3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblusername2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(1, 1, 1)
                        .addGroup(jpredrightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txted, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtcvv, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(117, Short.MAX_VALUE))
        );

        btnconfirm.setBackground(new java.awt.Color(153, 153, 255));
        btnconfirm.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btnconfirm.setForeground(new java.awt.Color(255, 255, 255));
        btnconfirm.setText("CONFIRM");
        btnconfirm.setBorder(null);
        btnconfirm.setBorderPainted(false);
        btnconfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnconfirmActionPerformed(evt);
            }
        });

        cbward.setName(""); // NOI18N
        cbward.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbwardActionPerformed(evt);
            }
        });

        blncancle.setBackground(new java.awt.Color(153, 153, 255));
        blncancle.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        blncancle.setForeground(new java.awt.Color(255, 255, 255));
        blncancle.setText("CANCLE");
        blncancle.setBorder(null);
        blncancle.setBorderPainted(false);
        blncancle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                blncancleActionPerformed(evt);
            }
        });

        btnclose3.setBackground(new java.awt.Color(249, 249, 249));
        btnclose3.setFont(new java.awt.Font("Impact", 0, 18)); // NOI18N
        btnclose3.setForeground(new java.awt.Color(255, 255, 255));
        btnclose3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/back2.png"))); // NOI18N
        btnclose3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        btnclose3.setBorderPainted(false);
        btnclose3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnclose3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblselectdoctor)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(blncancle, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnconfirm, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cbdoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbward, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addComponent(btnclose3, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jpredright, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jpredright, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(btnclose3, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblselectdoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbward, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbdoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnconfirm, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(blncancle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(710, 460));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cbdoctorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbdoctorMouseClicked

    }//GEN-LAST:event_cbdoctorMouseClicked

    private void cbdoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbdoctorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbdoctorActionPerformed

    private void btnclose1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclose1ActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnclose1ActionPerformed

    private void btnconfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnconfirmActionPerformed
        String doctorName = cbdoctor.getSelectedItem().toString();

// Get user input from previous form (name, age, illness, phone)
// You must have stored them in `payment` using constructor or variables when opening this frame

// Create patient object and calculate bill
Patient patient = new Patient();
        double finalBill = patient.calculateFinalBill(doctorName);
        confirm cf = new confirm(name, age, illness, phonenum , finalBill);
        cf.setVisible(true);
        this.dispose();     

    // Close current payment frame if needed
    
    }//GEN-LAST:event_btnconfirmActionPerformed

    private void cbwardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbwardActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbwardActionPerformed

    private void blncancleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_blncancleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_blncancleActionPerformed

    private void btnclose3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclose3ActionPerformed
        appoinment app = new appoinment();
        app.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnclose3ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new payment().setVisible(true);
            }
        });
    }



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton blncancle;
    private javax.swing.JButton btnclose;
    private javax.swing.JButton btnclose1;
    private javax.swing.JButton btnclose3;
    private javax.swing.JButton btnconfirm;
    public javax.swing.JComboBox<String> cbdoctor;
    private javax.swing.JComboBox<String> cbward;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel jpredright;
    private javax.swing.JLabel lblselectdoctor;
    private javax.swing.JLabel lblusername;
    private javax.swing.JLabel lblusername1;
    private javax.swing.JLabel lblusername2;
    private javax.swing.JLabel lblusername3;
    public javax.swing.JTable tbdoc;
    private javax.swing.JTextField txtcvv;
    private javax.swing.JTextField txted;
    private javax.swing.JTextField txtname;
    private javax.swing.JTextField txtnumber;
    // End of variables declaration//GEN-END:variables

    
}
