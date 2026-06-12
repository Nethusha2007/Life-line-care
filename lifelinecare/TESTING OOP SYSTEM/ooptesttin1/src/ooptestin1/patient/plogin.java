/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ooptestin1.patient;
import ooptestin1.select;

public class plogin extends javax.swing.JFrame {

    public plogin() {
        initComponents();
        
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 32767));
        jPanel2 = new javax.swing.JPanel();
        jpwhitefull = new javax.swing.JPanel();
        lbllogin = new javax.swing.JLabel();
        lblusername = new javax.swing.JLabel();
        jpredright2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        btnregister = new javax.swing.JButton();
        btncancle = new javax.swing.JButton();
        txtusername = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblpassword1 = new javax.swing.JLabel();
        txtpassword = new javax.swing.JTextField();
        btnclose3 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnclose = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jpwhitefull.setBackground(new java.awt.Color(255, 255, 255));
        jpwhitefull.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbllogin.setFont(new java.awt.Font("Impact", 0, 36)); // NOI18N
        lbllogin.setForeground(new java.awt.Color(153, 153, 153));
        lbllogin.setText("LOGIN");
        jpwhitefull.add(lbllogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 30, -1, -1));

        lblusername.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblusername.setForeground(new java.awt.Color(51, 51, 51));
        lblusername.setText("USERNAME");
        jpwhitefull.add(lblusername, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 90, -1, 30));

        jpredright2.setBackground(new java.awt.Color(153, 153, 255));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/examination (1).png"))); // NOI18N

        javax.swing.GroupLayout jpredright2Layout = new javax.swing.GroupLayout(jpredright2);
        jpredright2.setLayout(jpredright2Layout);
        jpredright2Layout.setHorizontalGroup(
            jpredright2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpredright2Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(72, Short.MAX_VALUE))
        );
        jpredright2Layout.setVerticalGroup(
            jpredright2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpredright2Layout.createSequentialGroup()
                .addGap(120, 120, 120)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(129, Short.MAX_VALUE))
        );

        jpwhitefull.add(jpredright2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        btnregister.setBackground(new java.awt.Color(153, 153, 255));
        btnregister.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btnregister.setForeground(new java.awt.Color(255, 255, 255));
        btnregister.setText("LOGIN");
        btnregister.setBorder(null);
        btnregister.setBorderPainted(false);
        btnregister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregisterActionPerformed(evt);
            }
        });
        jpwhitefull.add(btnregister, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 350, 100, 40));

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
        jpwhitefull.add(btncancle, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 350, 100, 40));

        txtusername.setBackground(new java.awt.Color(249, 249, 249));
        txtusername.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtusername.setForeground(new java.awt.Color(51, 51, 51));
        txtusername.setText("     ");
        txtusername.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));
        jpwhitefull.add(txtusername, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 120, 220, 52));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/padlock.png"))); // NOI18N
        jpwhitefull.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 220, 40, 38));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/medical-assistance.png"))); // NOI18N
        jpwhitefull.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 130, -1, 23));

        lblpassword1.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        lblpassword1.setForeground(new java.awt.Color(51, 51, 51));
        lblpassword1.setText("PASSWORD");
        jpwhitefull.add(lblpassword1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 180, -1, 30));

        txtpassword.setBackground(new java.awt.Color(249, 249, 249));
        txtpassword.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        txtpassword.setForeground(new java.awt.Color(51, 51, 51));
        txtpassword.setText("     ");
        txtpassword.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51)));
        jpwhitefull.add(txtpassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 210, 220, 52));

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
        jpwhitefull.add(btnclose3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 10, 60, 34));

        jLabel3.setText("Dont have an account ");
        jpwhitefull.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 290, 120, -1));

        jLabel4.setFont(new java.awt.Font("Poor Richard", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 255));
        jLabel4.setText("SIGN UP");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jpwhitefull.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 290, -1, -1));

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
        jpwhitefull.add(btnclose, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 0, 50, 30));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpwhitefull, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpwhitefull, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(710, 460));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btncancleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancleActionPerformed
        txtusername.setText("   ");
        txtpassword.setText("   ");
    }//GEN-LAST:event_btncancleActionPerformed

    private void btnregisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregisterActionPerformed
    
    String username = txtusername.getText();
    String password = txtpassword.getText();

    Patient db = new Patient();
    db.loginUser(username, password);
        
       
    }//GEN-LAST:event_btnregisterActionPerformed
   
    private void btnclose3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclose3ActionPerformed
        select s = new select();
        s.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnclose3ActionPerformed

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        psignup p1 = new psignup();
        p1.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel4MouseClicked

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
            java.util.logging.Logger.getLogger(plogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(plogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(plogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(plogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new plogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncancle;
    private javax.swing.JButton btnclose;
    private javax.swing.JButton btnclose3;
    private javax.swing.JButton btnregister;
    private javax.swing.Box.Filler filler1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    public javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jpredright2;
    private javax.swing.JPanel jpwhitefull;
    private javax.swing.JLabel lbllogin;
    private javax.swing.JLabel lblpassword1;
    private javax.swing.JLabel lblusername;
    private javax.swing.JTextField txtpassword;
    private javax.swing.JTextField txtusername;
    // End of variables declaration//GEN-END:variables
}
