
package ABC_FOOD_APP_EVN;
import PS.*;
import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import java.sql.*;


public class SIGNUP extends javax.swing.JFrame {

    
    public SIGNUP() {
        initComponents();
        Img();
    }
    
    public void Refresh(){this.setVisible(false);
        new SIGNUP().setVisible(true);}
    
    public void Clear(){
    emp_id.setText("");
    emp_name.setText("");
    emp_email.setText("");
    emp_cell.setText("");
    emp_pass.setText("");
    emp_role.setText("");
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

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        exit = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        signup = new javax.swing.JButton();
        login = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        emp_id = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        emp_name = new javax.swing.JTextField();
        emp_email = new javax.swing.JTextField();
        emp_role = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        emp_cell = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        emp_pass = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SIGNUP WIN");
        setMinimumSize(new java.awt.Dimension(600, 500));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 255, 204));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 60, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, -1));

        jLabel1.setBackground(new java.awt.Color(204, 255, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 0));
        jLabel1.setText("ABC FOODS -SIGNUP");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 10, -1, -1));

        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        getContentPane().add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 10, 40, 30));

        clear.setBackground(new java.awt.Color(204, 204, 255));
        clear.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        clear.setForeground(new java.awt.Color(0, 0, 255));
        clear.setText("CLEAR");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 420, 110, 40));

        signup.setBackground(new java.awt.Color(204, 204, 255));
        signup.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        signup.setForeground(new java.awt.Color(0, 0, 255));
        signup.setText("SIGNUP");
        signup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signupActionPerformed(evt);
            }
        });
        getContentPane().add(signup, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 420, 110, 40));

        login.setBackground(new java.awt.Color(204, 204, 255));
        login.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        login.setForeground(new java.awt.Color(0, 0, 255));
        login.setText("LOGIN");
        login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginActionPerformed(evt);
            }
        });
        getContentPane().add(login, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 420, 110, 40));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel2.setText("EMP ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 90, 70, -1));

        emp_id.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 90, 240, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel3.setText("EMP NAME");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 150, 80, -1));

        emp_name.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 150, 240, -1));

        emp_email.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 210, 240, -1));

        emp_role.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        emp_role.setText("EMP ROLE");
        getContentPane().add(emp_role, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 250, 80, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel5.setText("EMP CELL");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 280, 70, -1));

        emp_cell.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_cell, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 280, 240, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel6.setText("EMP PASSWORD");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 340, 130, -1));

        emp_pass.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 340, 240, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel7.setText("EMP EMAIL");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 210, 80, -1));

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

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        Clear();
    }//GEN-LAST:event_clearActionPerformed

    private void signupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signupActionPerformed
        //input from user
        String emp_id = this.emp_id.getText().trim();
        String emp_name = this.emp_name.getText().trim();
        String emp_email = this.emp_email.getText().trim();
        String emp_cell = this.emp_cell.getText().trim();
        String emp_pass = this.emp_pass.getText().trim();
        // encrypt
        String enc_pass = AES.Encrypt(emp_pass);
        System.out.println(enc_pass);
        // decrypt
        String dec_pass = AES.Decrypt(enc_pass);
        System.out.println(dec_pass);
        // idt 
        SimpleDateFormat frt = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
        Date dt = new Date();
        String idt = frt.format(dt);
        System.out.println(idt);
        String emp_role = "";
        // validate
        if(emp_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_id----"); return;}
         if(!REGEX.Eid_validate(emp_id)){
        JOptionPane.showMessageDialog(this, "Id not in format - e1 - min 2 chars");
        return;}
        if(emp_name.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_name----"); return;}
         if(!REGEX.Name_validate(emp_name)){
        JOptionPane.showMessageDialog(this, "NAME format - min 2 chars");
        return;}
        if(emp_email.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_email----"); return;}
        if(!REGEX.Email_validate(emp_email)){
        JOptionPane.showMessageDialog(this, "EMAIL NOT IN FORMAT \n- Email domain must be .adm@abc.com or .emp@abc.com");
        return;}
        // emp_role
        if(emp_email.endsWith(".adm@abc.com")){emp_role = "admin";}
        else if (emp_email.endsWith(".emp@abc.com")){emp_role = "employee";}
        else {JOptionPane.showMessageDialog(this, "EMAIL NOT IN FORMAT \n- Email domain must be .adm@abc.com or .emp@abc.com");}
        JOptionPane.showMessageDialog(this, emp_role);
        this.emp_role.setText(emp_role);
        if(emp_cell.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_cell----"); return;}
        if(!REGEX.Cell_validate(emp_cell)){
        JOptionPane.showMessageDialog(this, "CELL NUMBER NOT IN CORRECT FORMAT. \nMust have 10 didgits. \n - start from 9,8,7,6");
        return;}
        if(emp_pass.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_pass----"); return;}
        if(!REGEX.Password_validate(emp_pass)){
        JOptionPane.showMessageDialog(this, "Password NOT IN FORMAT\n-1 upper and lower case\n-one number\n-one SP char\n-min of 4 chars");
        return;}
        
        // store in db - insert - c
        try(Connection con = JDBC.Conn()){
            String sql = "sp_emp_ins ?,?,?,?,?,?,?,?";
            PreparedStatement ps = con.prepareStatement(sql);
            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, emp_id);
            cs.setString(2, emp_name);
            cs.setString(3, emp_email);
            cs.setString(4, emp_cell);
            cs.setString(5, enc_pass);
            cs.setString(6, emp_role);
            cs.setString(7, idt);
            cs.registerOutParameter(8, Types.VARCHAR);
            cs.execute();
            String res = cs.getString(8);
           JOptionPane.showMessageDialog(this, res);
        System.out.println(res);
        Clear();
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
        System.err.println(ex.getMessage());}
        
    }//GEN-LAST:event_signupActionPerformed

    private void loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginActionPerformed
         this.setVisible(false);
        new LOGIN().setVisible(true);
    }//GEN-LAST:event_loginActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SIGNUP().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton clear;
    private javax.swing.JTextField emp_cell;
    private javax.swing.JTextField emp_email;
    private javax.swing.JTextField emp_id;
    private javax.swing.JTextField emp_name;
    private javax.swing.JTextField emp_pass;
    private javax.swing.JLabel emp_role;
    private javax.swing.JButton exit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton login;
    private javax.swing.JButton signup;
    // End of variables declaration//GEN-END:variables
}
