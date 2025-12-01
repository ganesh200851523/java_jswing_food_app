
package ABC_FOOD_APP_EVN;
import PS.*;
import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import java.sql.*;

public class LOGIN extends javax.swing.JFrame {

   
    public LOGIN() {
        initComponents();
        Img();
    }

    public void Clear(){
   
    emp_email.setText("");
  
    emp_pass.setText("");
    }
    
     public void Img(){
          ImageIcon icon = new ImageIcon(getClass().getResource("/Pimage/exit.png"));
        Image image = icon.getImage().getScaledInstance(exit.getWidth(), exit.getHeight(), 
                Image.SCALE_SMOOTH);
    exit.setIcon(new ImageIcon(image));
     }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        exit = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        signup = new javax.swing.JButton();
        login = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        emp_email = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        emp_pass = new javax.swing.JPasswordField();
        show_password = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LOGIN WIN");
        setMaximumSize(new java.awt.Dimension(500, 500));
        setMinimumSize(new java.awt.Dimension(500, 500));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 255, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 0));
        jLabel1.setText("ABC FOODS -LOGIN");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, 230, -1));

        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        getContentPane().add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 20, 40, 30));

        jPanel1.setBackground(new java.awt.Color(255, 204, 153));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 70, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, -1));

        signup.setBackground(new java.awt.Color(204, 204, 255));
        signup.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        signup.setForeground(new java.awt.Color(0, 0, 255));
        signup.setText("SIGNUP");
        signup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signupActionPerformed(evt);
            }
        });
        getContentPane().add(signup, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 420, 110, 40));

        login.setBackground(new java.awt.Color(204, 204, 255));
        login.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        login.setForeground(new java.awt.Color(0, 0, 255));
        login.setText("LOGIN");
        login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginActionPerformed(evt);
            }
        });
        getContentPane().add(login, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 420, 110, 40));

        clear.setBackground(new java.awt.Color(204, 204, 255));
        clear.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        clear.setForeground(new java.awt.Color(0, 0, 255));
        clear.setText("CLEAR");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 420, 110, 40));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel4.setText("EMP EMAIL");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 110, 80, -1));

        emp_email.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 160, 300, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel6.setText("EMP PASSWORD");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 230, 130, -1));
        getContentPane().add(emp_pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 280, 300, 30));

        show_password.setText("SHOW PASSWORD");
        show_password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                show_passwordActionPerformed(evt);
            }
        });
        getContentPane().add(show_password, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 340, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed

        int res = JOptionPane.showConfirmDialog(this,
            "r u want to exit?",
            "EXIT",
            JOptionPane.YES_NO_OPTION);

        if(res == JOptionPane.YES_OPTION){
            this.setVisible(false);
            new HOME().setVisible(true);}
    }//GEN-LAST:event_exitActionPerformed

    private void signupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signupActionPerformed
         this.setVisible(false);
        new SIGNUP().setVisible(true);
    }//GEN-LAST:event_signupActionPerformed

    private void loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginActionPerformed
         //input from user
    
        String emp_email = this.emp_email.getText().trim();
        String emp_pass = this.emp_pass.getText().trim();
        // encrypt
        String enc_pass = AES.Encrypt(emp_pass);
        System.out.println(enc_pass);
        
        // validate
        if(emp_email.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_email----"); return;}
        if(!REGEX.Email_validate(emp_email)){
        JOptionPane.showMessageDialog(this, "EMAIL NOT IN FORMAT \n- Email domain must be .adm@abc.com or .emp@abc.com");
        return;}
        if(emp_pass.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_pass----"); return;}
        if(!REGEX.Password_validate(emp_pass)){
        JOptionPane.showMessageDialog(this, "Password NOT IN FORMAT\n-1 upper and lower case\n-one number\n-one SP char\n-min of 4 chars");
        return;}

        try(Connection con = JDBC.Conn()){
            String sql = "sp_emp_login ?,?,?,?,?";
            PreparedStatement ps = con.prepareStatement(sql);
            CallableStatement cs = con.prepareCall(sql);
        
            cs.setString(1, emp_email);
            cs.setString(2, enc_pass);
            cs.registerOutParameter(3, Types.VARCHAR);
             cs.registerOutParameter(4, Types.VARCHAR);
              cs.registerOutParameter(5, Types.VARCHAR);
            cs.execute();
            String res = cs.getString(3);
            String emp_name = cs.getString(4);
            String emp_role = cs.getString(5);
//           JOptionPane.showMessageDialog(this, res+"-"+emp_name+"-"+emp_role);
           if(res.contains("login")){
               if(emp_role.endsWith("admin")){
            this.setVisible(false);
        new HOME().setVisible(true);}
               else {JOptionPane.showMessageDialog(this, "ONLY ADMINS R ALLOWED----");}
           }
           else {JOptionPane.showMessageDialog(this, res);}
           
        System.out.println(res);
//        Clear();
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
        System.err.println(ex.getMessage());}
    }//GEN-LAST:event_loginActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        Clear();
    }//GEN-LAST:event_clearActionPerformed

    private void show_passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_show_passwordActionPerformed
        if(show_password.isSelected()){emp_pass.setEchoChar((char)0);}
        else {emp_pass.setEchoChar('*');}
    }//GEN-LAST:event_show_passwordActionPerformed

    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LOGIN().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton clear;
    private javax.swing.JTextField emp_email;
    private javax.swing.JPasswordField emp_pass;
    private javax.swing.JButton exit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton login;
    private javax.swing.JCheckBox show_password;
    private javax.swing.JButton signup;
    // End of variables declaration//GEN-END:variables
}
