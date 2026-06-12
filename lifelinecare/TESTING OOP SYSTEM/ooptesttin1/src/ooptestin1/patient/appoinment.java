/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ooptestin1.patient;
import ooptestin1.doctor.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import ooptestin1.patient.spatient;
public class appoinment extends javax.swing.JFrame {

 
    public appoinment() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpwhitefull = new javax.swing.JPanel();
        txtname = new javax.swing.JTextField();
        txtage = new javax.swing.JTextField();
        txtillness = new javax.swing.JTextField();
        txtphonenum = new javax.swing.JTextField();
        lblusername = new javax.swing.JLabel();
        lblusername1 = new javax.swing.JLabel();
        lblusername2 = new javax.swing.JLabel();
        lblusername4 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btncancle = new javax.swing.JButton();
        btnnext = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnclose = new javax.swing.JButton();
        btnclose3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        jpwhitefull.setBackground(new java.awt.Color(255, 255, 255));
        jpwhitefull.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtname.setBackground(new java.awt.Color(249, 249, 249));
        txtname.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtname.setForeground(new java.awt.Color(51, 51, 51));
        txtname.setText("     ");
        txtname.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));
        jpwhitefull.add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, 270, 52));

        txtage.setBackground(new java.awt.Color(249, 249, 249));
        txtage.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtage.setForeground(new java.awt.Color(51, 51, 51));
        txtage.setText("     ");
        txtage.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));
        jpwhitefull.add(txtage, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 180, 270, 52));

        txtillness.setBackground(new java.awt.Color(249, 249, 249));
        txtillness.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtillness.setForeground(new java.awt.Color(51, 51, 51));
        txtillness.setText("     ");
        txtillness.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));
        jpwhitefull.add(txtillness, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 270, 52));

        txtphonenum.setBackground(new java.awt.Color(249, 249, 249));
        txtphonenum.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtphonenum.setForeground(new java.awt.Color(51, 51, 51));
        txtphonenum.setText("     ");
        txtphonenum.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));
        jpwhitefull.add(txtphonenum, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 280, 270, 52));

        lblusername.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername.setForeground(new java.awt.Color(51, 51, 51));
        lblusername.setText("NAME");
        jpwhitefull.add(lblusername, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 150, -1, 30));

        lblusername1.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername1.setForeground(new java.awt.Color(51, 51, 51));
        lblusername1.setText("AGE");
        jpwhitefull.add(lblusername1, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 150, -1, 30));

        lblusername2.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername2.setForeground(new java.awt.Color(51, 51, 51));
        lblusername2.setText("ILLNESS");
        jpwhitefull.add(lblusername2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 250, -1, 30));

        lblusername4.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername4.setForeground(new java.awt.Color(51, 51, 51));
        lblusername4.setText("PHONE NUMBER");
        jpwhitefull.add(lblusername4, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 250, -1, 30));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/DOCA (1).png"))); // NOI18N
        jpwhitefull.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, -1, -1));

        btncancle.setBackground(new java.awt.Color(153, 153, 255));
        btncancle.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btncancle.setForeground(new java.awt.Color(255, 255, 255));
        btncancle.setText("CANCLE");
        btncancle.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));
        btncancle.setBorderPainted(false);
        btncancle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancleActionPerformed(evt);
            }
        });
        jpwhitefull.add(btncancle, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 390, 100, 40));

        btnnext.setBackground(new java.awt.Color(153, 153, 255));
        btnnext.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btnnext.setForeground(new java.awt.Color(255, 255, 255));
        btnnext.setText("NEXT");
        btnnext.setBorder(null);
        btnnext.setBorderPainted(false);
        btnnext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnnextActionPerformed(evt);
            }
        });
        jpwhitefull.add(btnnext, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 390, 100, 40));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/patient.png"))); // NOI18N
        jpwhitefull.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/inpatient.png"))); // NOI18N
        jpwhitefull.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 140, 40, 40));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/old-typical-phone (1).png"))); // NOI18N
        jpwhitefull.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 240, 40, 40));

        jPanel1.setBackground(new java.awt.Color(153, 153, 255));

        jLabel1.setFont(new java.awt.Font("Impact", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(234, 234, 234));
        jLabel1.setText("MAKE AN APPOINMENT");

        btnclose.setBackground(new java.awt.Color(255, 51, 51));
        btnclose.setForeground(new java.awt.Color(255, 255, 255));
        btnclose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Screenshot 2025-06-13 142932.png"))); // NOI18N
        btnclose.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        btnclose.setBorderPainted(false);
        btnclose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncloseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(198, 198, 198)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 144, Short.MAX_VALUE)
                .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(btnclose, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jpwhitefull.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 100));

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
        jpwhitefull.add(btnclose3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 390, 60, 34));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpwhitefull, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpwhitefull, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(710, 460));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btncancleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancleActionPerformed
        txtname.setText("   ");
        txtphonenum.setText("   ");
        txtillness.setText("   ");
        txtage.setText("   ");
    }//GEN-LAST:event_btncancleActionPerformed

    private void btnnextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnextActionPerformed
   
        String name = txtname.getText();
    String age = txtage.getText();
    String illness = txtillness.getText();
    String phonenum = txtphonenum.getText(); 

    Doctor db = new Doctor();
    db.addAppoinment(name , age , illness , phonenum);
        payment pay = new payment(name, age, illness, phonenum);
        pay.setVisible(true);
        this.dispose();
   
    
    }//GEN-LAST:event_btnnextActionPerformed

    private void btnclose3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclose3ActionPerformed
        spatient s1 = new spatient();
        s1.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnclose3ActionPerformed

    private void btncloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncloseActionPerformed
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btncloseActionPerformed
    


    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(appoinment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(appoinment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(appoinment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(appoinment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new appoinment().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncancle;
    private javax.swing.JButton btnclose;
    private javax.swing.JButton btnclose3;
    private javax.swing.JButton btnnext;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jpwhitefull;
    private javax.swing.JLabel lblusername;
    private javax.swing.JLabel lblusername1;
    private javax.swing.JLabel lblusername2;
    private javax.swing.JLabel lblusername4;
    private javax.swing.JTextField txtage;
    private javax.swing.JTextField txtillness;
    private javax.swing.JTextField txtname;
    private javax.swing.JTextField txtphonenum;
    // End of variables declaration//GEN-END:variables
}
