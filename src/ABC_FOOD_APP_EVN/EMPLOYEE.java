
package ABC_FOOD_APP_EVN;
import PS.*;
import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class EMPLOYEE extends javax.swing.JFrame {

   
    public EMPLOYEE() {
        initComponents();
        Img();
    }

    public void Refresh(){
        this.setVisible(false);
        new EMPLOYEE().setVisible(true);
    }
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

        jLabel1 = new javax.swing.JLabel();
        exit = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();
        get = new javax.swing.JButton();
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
        clear = new javax.swing.JButton();
        edit = new javax.swing.JButton();
        delete = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("EMPLOYEE WIN");
        setMaximumSize(new java.awt.Dimension(700, 500));
        setMinimumSize(new java.awt.Dimension(700, 500));
        setPreferredSize(new java.awt.Dimension(700, 500));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 255, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 0));
        jLabel1.setText("ABC FOODS - EMPLOYEE");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 10, 290, -1));

        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        getContentPane().add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 10, 50, 30));

        tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbl);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, 350, 200));

        get.setText("GET");
        get.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                getActionPerformed(evt);
            }
        });
        getContentPane().add(get, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 330, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel2.setText("EMP ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 70, -1));

        emp_id.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        emp_id.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                emp_idFocusLost(evt);
            }
        });
        getContentPane().add(emp_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, 240, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel3.setText("EMP NAME");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 140, 80, -1));

        emp_name.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 240, -1));

        emp_email.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 240, -1));

        emp_role.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        emp_role.setText("EMP ROLE");
        getContentPane().add(emp_role, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 270, 80, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel5.setText("EMP CELL");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 300, 70, -1));

        emp_cell.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_cell, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 240, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel6.setText("EMP PASSWORD");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 370, 130, -1));

        emp_pass.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 410, 240, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel7.setText("EMP EMAIL");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 200, 80, -1));

        clear.setText("CLEAR");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 400, -1, -1));

        edit.setText("EDIT");
        edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editActionPerformed(evt);
            }
        });
        getContentPane().add(edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 400, -1, -1));

        delete.setText("DELETE");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        getContentPane().add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 400, -1, -1));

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
            new DASH().setVisible(true);}
    }//GEN-LAST:event_exitActionPerformed

    private void getActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_getActionPerformed
       
        Get();
        
    }//GEN-LAST:event_getActionPerformed

    public void Get(){
    try(Connection con = JDBC.Conn()){
         String sql = "SELECT * FROM tbl_emp";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","NAME","EMAIL","CELL","ROLE"}, 0);
            
            while(rs.next()){
             String emp_id = rs.getString("emp_id");
        String emp_name = rs.getString("emp_name");
        String emp_email = rs.getString("emp_email");
        String emp_cell = rs.getString("emp_cell");
        String emp_role = rs.getString("emp_role");
            model.addRow(new Object[]{emp_id,emp_name,emp_email,emp_cell,emp_role});
            }
            tbl.setModel(model);
        
        }
        catch(Exception ex1 ){System.err.println(ex1);
        JOptionPane.showMessageDialog(this, ex1.getMessage());}
    }
    private void editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editActionPerformed
        //input from user
        String emp_id = this.emp_id.getText().trim();
        String emp_name = this.emp_name.getText().trim();
        String emp_email = this.emp_email.getText().trim();
        String emp_cell = this.emp_cell.getText().trim();
        String emp_pass = this.emp_pass.getText().trim();
        // encrypt
        String enc_pass = AES.Encrypt(emp_pass);
        System.out.println(enc_pass);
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
            String sql = "sp_emp_upd ?,?,?,?,?,?,?,?";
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
        Get();
        Clear(); 
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
        System.err.println(ex.getMessage());}
    }//GEN-LAST:event_editActionPerformed

    private void emp_idFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_emp_idFocusLost
         //input from user
        String emp_id = this.emp_id.getText().trim();
        // validate
        if(emp_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_id----"); return;}
         if(!REGEX.Eid_validate(emp_id)){
        JOptionPane.showMessageDialog(this, "Id not in format - e1 - min 2 chars");
        return;}
        try(Connection con = JDBC.Conn()){
            String sql = "sp_emp_get_id ?,?";
            CallableStatement cs = con.prepareCall(sql);
            // input
            cs.setString(1, emp_id);
            // output
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.execute();
            ResultSet rs = cs.getResultSet();
            
            if(rs.next()){
            this.emp_id.setText(rs.getString("emp_id"));
             this.emp_name.setText(rs.getString("emp_name"));
               this.emp_email.setText(rs.getString("emp_email"));
                 this.emp_cell.setText(rs.getString("emp_cell"));
                   this.emp_role.setText(rs.getString("emp_role"));
                     this.emp_pass.setText(AES.Decrypt(rs.getString("emp_pass")));
            }
            
            String res = cs.getString(2);
           JOptionPane.showMessageDialog(this, res);
        System.out.println(res);
     
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
        System.err.println(ex.getMessage());}
    }//GEN-LAST:event_emp_idFocusLost

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        Refresh();
    }//GEN-LAST:event_clearActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
         //input from user
        String emp_id = this.emp_id.getText().trim();
        // validate
        if(emp_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter emp_id----"); return;}
         if(!REGEX.Eid_validate(emp_id)){
        JOptionPane.showMessageDialog(this, "Id not in format - e1 - min 2 chars");
        return;}
         
          int res1 = JOptionPane.showConfirmDialog(this,
            "r u want to delete?",
            "DELETE",
            JOptionPane.YES_NO_OPTION);

        if(res1 != JOptionPane.YES_OPTION){return; }
         
        try(Connection con = JDBC.Conn()){
            String sql = "sp_emp_del ?,?";
            CallableStatement cs = con.prepareCall(sql);
            // input
            cs.setString(1, emp_id);
            // output
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.execute(); 
            String res = cs.getString(2);
           JOptionPane.showMessageDialog(this, res);
        System.out.println(res);
        Get();
        Clear();
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
        System.err.println(ex.getMessage());}
    }//GEN-LAST:event_deleteActionPerformed

    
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
            java.util.logging.Logger.getLogger(EMPLOYEE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EMPLOYEE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EMPLOYEE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EMPLOYEE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EMPLOYEE().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton clear;
    private javax.swing.JButton delete;
    private javax.swing.JButton edit;
    private javax.swing.JTextField emp_cell;
    private javax.swing.JTextField emp_email;
    private javax.swing.JTextField emp_id;
    private javax.swing.JTextField emp_name;
    private javax.swing.JTextField emp_pass;
    private javax.swing.JLabel emp_role;
    private javax.swing.JButton exit;
    private javax.swing.JButton get;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbl;
    // End of variables declaration//GEN-END:variables
}
