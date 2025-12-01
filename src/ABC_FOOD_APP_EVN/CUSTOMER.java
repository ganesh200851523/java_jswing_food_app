
package ABC_FOOD_APP_EVN;
import PS.*;
import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class CUSTOMER extends javax.swing.JFrame {

    
    public CUSTOMER() {
        initComponents();
        Img();
         Get();
    }

     public void Refresh(){
        this.setVisible(false);
        new CUSTOMER().setVisible(true);
    }
    public void Img(){
          ImageIcon icon = new ImageIcon(getClass().getResource("/Pimage/exit.png"));
        Image image = icon.getImage().getScaledInstance(exit.getWidth(), exit.getHeight(), 
                Image.SCALE_SMOOTH);
    exit.setIcon(new ImageIcon(image));
     }
    
    public void Get(){
    try(Connection con = JDBC.Conn()){
         String sql = "SELECT * FROM tbl_cus";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","NAME","EMAIL","CELL"}, 0);
            while(rs.next()){
             String cus_id = rs.getString("cus_id");
        String cus_name = rs.getString("cus_name");
        String cus_email = rs.getString("cus_email");
        String cus_cell = rs.getString("cus_cell");
            model.addRow(new Object[]{cus_id,cus_name,cus_email,cus_cell});
            }
            tbl.setModel(model);
        }
        catch(Exception ex1 ){System.err.println(ex1);
        JOptionPane.showMessageDialog(this, ex1.getMessage());}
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
        cus_id = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cus_name = new javax.swing.JTextField();
        cus_email = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cus_cell = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cus_pass = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        clear = new javax.swing.JButton();
        add = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        edit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CUSTOMER WIN");
        setMaximumSize(new java.awt.Dimension(700, 500));
        setMinimumSize(new java.awt.Dimension(700, 500));
        setPreferredSize(new java.awt.Dimension(700, 500));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 255, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 0));
        jLabel1.setText("ABC FOODS - CUSTOMER");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 20, 290, -1));

        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        getContentPane().add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 20, 50, 30));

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
        jLabel2.setText("CUS ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 70, -1));

        cus_id.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        cus_id.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                cus_idFocusLost(evt);
            }
        });
        getContentPane().add(cus_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, 240, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel3.setText("CUS NAME");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 140, 80, -1));

        cus_name.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(cus_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 240, -1));

        cus_email.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(cus_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 240, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel5.setText("CUS CELL");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 270, 70, -1));

        cus_cell.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(cus_cell, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 240, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel6.setText("CUS PASSWORD");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 340, 130, -1));

        cus_pass.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(cus_pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 240, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel7.setText("CUS EMAIL");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 200, 80, -1));

        clear.setText("CLEAR");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 400, -1, -1));

        add.setText("ADD");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        getContentPane().add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 340, -1, -1));

        delete.setText("DELETE");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        getContentPane().add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 400, -1, -1));

        edit.setText("EDIT");
        edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editActionPerformed(evt);
            }
        });
        getContentPane().add(edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 400, -1, -1));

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

    private void cus_idFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_cus_idFocusLost
        //input from user
        String cus_id = this.cus_id.getText().trim();
        // validate
       if(cus_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter id----"); return;}
        if(!REGEX.Cid_validate(cus_id)){
            JOptionPane.showMessageDialog(this, "Id not in format - c1 - min 2 chars");
            return;}
        try(Connection con = JDBC.Conn()){
            String sql = "sp_cus_get_id ?,?";
            CallableStatement cs = con.prepareCall(sql);
            // input
            cs.setString(1, cus_id);
            // output
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.execute();
            ResultSet rs = cs.getResultSet();

            if(rs.next()){
                this.cus_id.setText(rs.getString("cus_id"));
                this.cus_name.setText(rs.getString("cus_name"));
                this.cus_email.setText(rs.getString("cus_email"));
                this.cus_cell.setText(rs.getString("cus_cell"));
                this.cus_pass.setText(AES.Decrypt(rs.getString("cus_pass")));
            }
            String res = cs.getString(2);
            JOptionPane.showMessageDialog(this, res);
            System.out.println(res);
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
            System.err.println(ex.getMessage());}
    }//GEN-LAST:event_cus_idFocusLost

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        Refresh();
    }//GEN-LAST:event_clearActionPerformed

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
        //input from user
        String cus_id = this.cus_id.getText().trim();
        String cus_name = this.cus_name.getText().trim();
        String cus_email = this.cus_email.getText().trim();
        String cus_cell = this.cus_cell.getText().trim();
        String cus_pass = this.cus_pass.getText().trim();
        // encrypt
        String enc_pass = AES.Encrypt(cus_pass);
        // idt
        SimpleDateFormat frt = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
        Date dt = new Date();
        String idt = frt.format(dt);
        
        // validate
        if(cus_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter id----"); return;}
        if(!REGEX.Cid_validate(cus_id)){
            JOptionPane.showMessageDialog(this, "Id not in format - c1 - min 2 chars");
            return;}
        if(cus_name.isEmpty()){JOptionPane.showMessageDialog(this, "enter name----"); return;}
        if(!REGEX.Name_validate(cus_name)){
            JOptionPane.showMessageDialog(this, "NAME format - min 2 chars");
            return;}
        if(cus_email.isEmpty()){JOptionPane.showMessageDialog(this, "enter email----"); return;}
        if(!REGEX.Email_validate(cus_email)){
            JOptionPane.showMessageDialog(this, "EMAIL NOT IN FORMAT");
            return;}
        if(cus_cell.isEmpty()){JOptionPane.showMessageDialog(this, "enter cell----"); return;}
        if(!REGEX.Cell_validate(cus_cell)){
            JOptionPane.showMessageDialog(this, "CELL NUMBER NOT IN CORRECT FORMAT. \nMust have 10 didgits. \n - start from 9,8,7,6");
            return;}
        if(cus_pass.isEmpty()){JOptionPane.showMessageDialog(this, "enter pass----"); return;}
        if(!REGEX.Password_validate(cus_pass)){
            JOptionPane.showMessageDialog(this, "Password NOT IN FORMAT\n-1 upper and lower case\n-one number\n-one SP char\n-min of 4 chars");
            return;}

        // store in db - insert - c
        try(Connection con = JDBC.Conn()){
            String sql = "sp_cus_ins ?,?,?,?,?,?,?";
            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, cus_id);
            cs.setString(2, cus_name);
            cs.setString(3, cus_email);
            cs.setString(4, cus_cell);
            cs.setString(5, enc_pass);
            cs.setString(6, idt);
            cs.registerOutParameter(7, Types.VARCHAR);
            cs.execute();
            String res = cs.getString(7);
            JOptionPane.showMessageDialog(this, res);
            System.out.println(res);
//            Get();
            Refresh();
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
            System.err.println(ex.getMessage());}
    }//GEN-LAST:event_addActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
         //input from user
        String cus_id = this.cus_id.getText().trim();
        // validate
       if(cus_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter id----"); return;}
        if(!REGEX.Cid_validate(cus_id)){
            JOptionPane.showMessageDialog(this, "Id not in format - c1 - min 2 chars");
            return;}

        int res1 = JOptionPane.showConfirmDialog(this,
            "r u want to delete?",
            "DELETE",
            JOptionPane.YES_NO_OPTION);

        if(res1 != JOptionPane.YES_OPTION){return; }

        try(Connection con = JDBC.Conn()){
            String sql = "sp_cus_del ?,?";
            CallableStatement cs = con.prepareCall(sql);
            // input
            cs.setString(1, cus_id);
            // output
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.execute();
            String res = cs.getString(2);
            JOptionPane.showMessageDialog(this, res);
            System.out.println(res);
            Get();
            Refresh();
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
            System.err.println(ex.getMessage());}
    }//GEN-LAST:event_deleteActionPerformed

    private void editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editActionPerformed
        //input from user
        String cus_id = this.cus_id.getText().trim();
        String cus_name = this.cus_name.getText().trim();
        String cus_email = this.cus_email.getText().trim();
        String cus_cell = this.cus_cell.getText().trim();
        String cus_pass = this.cus_pass.getText().trim();
        // encrypt
        String enc_pass = AES.Encrypt(cus_pass);
        // idt
        SimpleDateFormat frt = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
        Date dt = new Date();
        String idt = frt.format(dt);
        
        // validate
        if(cus_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter id----"); return;}
        if(!REGEX.Cid_validate(cus_id)){
            JOptionPane.showMessageDialog(this, "Id not in format - c1 - min 2 chars");
            return;}
        if(cus_name.isEmpty()){JOptionPane.showMessageDialog(this, "enter name----"); return;}
        if(!REGEX.Name_validate(cus_name)){
            JOptionPane.showMessageDialog(this, "NAME format - min 2 chars");
            return;}
        if(cus_email.isEmpty()){JOptionPane.showMessageDialog(this, "enter email----"); return;}
        if(!REGEX.Email_validate(cus_email)){
            JOptionPane.showMessageDialog(this, "EMAIL NOT IN FORMAT");
            return;}
        if(cus_cell.isEmpty()){JOptionPane.showMessageDialog(this, "enter cell----"); return;}
        if(!REGEX.Cell_validate(cus_cell)){
            JOptionPane.showMessageDialog(this, "CELL NUMBER NOT IN CORRECT FORMAT. \nMust have 10 didgits. \n - start from 9,8,7,6");
            return;}
        if(cus_pass.isEmpty()){JOptionPane.showMessageDialog(this, "enter pass----"); return;}
        if(!REGEX.Password_validate(cus_pass)){
            JOptionPane.showMessageDialog(this, "Password NOT IN FORMAT\n-1 upper and lower case\n-one number\n-one SP char\n-min of 4 chars");
            return;}

        // store in db - insert - c
        try(Connection con = JDBC.Conn()){
            String sql = "sp_cus_upd ?,?,?,?,?,?,?";
            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, cus_id);
            cs.setString(2, cus_name);
            cs.setString(3, cus_email);
            cs.setString(4, cus_cell);
            cs.setString(5, enc_pass);
            cs.setString(6, idt);
            cs.registerOutParameter(7, Types.VARCHAR);
            cs.execute();
            String res = cs.getString(7);
            JOptionPane.showMessageDialog(this, res);
            System.out.println(res);
//            Get();
            Refresh();}
        catch(Exception e){JOptionPane.showMessageDialog(this, e.getMessage());
        System.err.println(e.getMessage());}
    }//GEN-LAST:event_editActionPerformed

    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CUSTOMER().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton add;
    private javax.swing.JButton clear;
    private javax.swing.JTextField cus_cell;
    private javax.swing.JTextField cus_email;
    private javax.swing.JTextField cus_id;
    private javax.swing.JTextField cus_name;
    private javax.swing.JTextField cus_pass;
    private javax.swing.JButton delete;
    private javax.swing.JButton edit;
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
