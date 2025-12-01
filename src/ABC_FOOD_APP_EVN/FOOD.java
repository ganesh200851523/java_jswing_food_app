
package ABC_FOOD_APP_EVN;
import PS.*;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import java.sql.*;
import javax.imageio.ImageIO;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class FOOD extends javax.swing.JFrame {

    /**
     * Creates new form FOOD
     */
    public FOOD() {
        initComponents();
        Img();
       Get_emp();
       Get();
    }

    public void Get(){
    try(Connection con = JDBC.Conn()){
         String sql = "SELECT * FROM tbl_food";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = new DefaultTableModel(new Object[]{"FOOD ID","NAME","PRICE","STOCK"}, 0);
            while(rs.next()){
             String food_id = rs.getString("food_id");
        String food_name = rs.getString("food_name");
        String food_price = rs.getString("food_price");
        String food_stock = rs.getString("food_stock");
            model.addRow(new Object[]{food_id,food_name,food_price,food_stock});
            }
            tbl.setModel(model);
        }
        catch(Exception ex1 ){System.err.println(ex1);
        JOptionPane.showMessageDialog(this, ex1.getMessage());}
    }
    public void Get_emp(){
     try(Connection con = JDBC.Conn()){
         String sql = "SELECT * FROM tbl_emp WHERE emp_role ='admin'";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
          emp_id.addItem("-id-");
            while(rs.next()){
             String emp_id = rs.getString("emp_id");
                 this.emp_id.addItem(emp_id);     
            }    
        }
        catch(Exception ex1 ){System.err.println(ex1);
        JOptionPane.showMessageDialog(this, ex1.getMessage());}
    }
     public void Refresh(){
        this.setVisible(false);
        new FOOD().setVisible(true);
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
        food_id = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        food_name = new javax.swing.JTextField();
        food_price = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        food_stock = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        clear = new javax.swing.JButton();
        add = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        edit = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        food_detail = new javax.swing.JTextArea();
        food_image_full = new javax.swing.JLabel();
        emp_id = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        food_image = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("FOOD WIN");
        setMinimumSize(new java.awt.Dimension(800, 500));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 255, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 0));
        jLabel1.setText("ABC FOODS -FOOD WIN");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, 280, -1));

        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        getContentPane().add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 10, 50, 30));

        tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbl);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 70, 350, 200));

        get.setText("GET");
        get.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                getActionPerformed(evt);
            }
        });
        getContentPane().add(get, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 290, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel2.setText("EMP ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 70, 70, -1));

        food_id.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        food_id.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                food_idFocusLost(evt);
            }
        });
        getContentPane().add(food_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 170, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel3.setText("FOOD NAME");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 130, 90, -1));

        food_name.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(food_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 170, -1));

        food_price.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(food_price, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 170, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel5.setText("FOOD STOCK");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 260, 100, -1));

        food_stock.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(food_stock, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, 170, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel6.setText("FOOD DETAIL");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 330, 100, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel7.setText("FOOD PRICE");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 190, 90, -1));

        clear.setText("CLEAR");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 360, -1, -1));

        add.setText("ADD");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        getContentPane().add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 300, -1, -1));

        delete.setText("DELETE");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        getContentPane().add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 360, -1, -1));

        edit.setText("EDIT");
        edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editActionPerformed(evt);
            }
        });
        getContentPane().add(edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 360, -1, -1));

        food_detail.setColumns(20);
        food_detail.setRows(5);
        jScrollPane2.setViewportView(food_detail);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 190, -1));

        food_image_full.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        food_image_full.setText("food_image_full");
        getContentPane().add(food_image_full, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 280, 120, 120));

        emp_id.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        getContentPane().add(emp_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 100, 100, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel8.setText("FOOD ID");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 70, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel9.setText("FOOD IMAGE");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 170, 90, -1));

        food_image.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        food_image.setText("food_image");
        getContentPane().add(food_image, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 220, 130, -1));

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

    private void food_idFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_food_idFocusLost
        //input from user
        String food_id = this.food_id.getText().trim();
        // validate
         if(food_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter id----"); return;}
       if(!REGEX.Fid_validate(food_id)){
            JOptionPane.showMessageDialog(this, "Id not in format - f1 - min 2 chars");
            return;}
        try(Connection con = JDBC.Conn()){
            String sql = "sp_food_get_id ?,?";
            CallableStatement cs = con.prepareCall(sql);
            // input
            cs.setString(1, food_id);
            // output
            cs.registerOutParameter(2, Types.VARCHAR);
            cs.execute();
            ResultSet rs = cs.getResultSet();

            if(rs.next()){
                this.food_id.setText(rs.getString("food_id"));
                this.emp_id.setSelectedItem(rs.getString("emp_id"));
                this.food_name.setText(rs.getString("food_name"));
                this.food_price.setText(rs.getString("food_price"));
                this.food_stock.setText(rs.getString("food_stock"));
                this.food_image.setText(rs.getString("food_image"));
                this.food_detail.setText(rs.getString("food_detail"));
                
                 String food_image = rs.getString("food_image");
                    File imageFile = new File("src/Simage/" + food_image);
                    
                    if (imageFile.exists()) {
                        BufferedImage bufferedImage = ImageIO.read(imageFile);
                        Image scaledImg = bufferedImage.getScaledInstance(
                                food_image_full.getWidth(),food_image_full.getHeight(), 
                                Image.SCALE_SMOOTH);
                        food_image_full.setIcon(new ImageIcon(scaledImg));
                    }
            }
            String res = cs.getString(2);
            JOptionPane.showMessageDialog(this, res);
            System.out.println(res);
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
            System.err.println(ex.getMessage());}
    }//GEN-LAST:event_food_idFocusLost

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        Refresh();
    }//GEN-LAST:event_clearActionPerformed

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed

        JFileChooser   jFileChooser  = new JFileChooser();
        jFileChooser.setDialogTitle("SELECT IMAGE");
         FileNameExtensionFilter imageFilter = new FileNameExtensionFilter(
                "Image Files", "jpg", "jpeg", "png", "gif", "bmp");
         jFileChooser.setFileFilter(imageFilter);

         int res1 = jFileChooser.showOpenDialog(this);
         if(res1== JFileChooser.APPROVE_OPTION){
         
             File file = jFileChooser.getSelectedFile();
             
             ImageIcon icon = new ImageIcon(new ImageIcon(file.getAbsolutePath())
                    .getImage().getScaledInstance(food_image_full.getWidth(), food_image_full.getHeight(),
                            Image.SCALE_SMOOTH));
            food_image_full.setIcon(icon);
            
            String img_name = file.getName();
             food_image.setText(img_name);
             
                try {
                    
                    String projectPath = System.getProperty("user.dir");
                String simagePath = projectPath + "\\src\\Simage";
//                D:\javaWorkSpace\ABC_FOOD_APP_EVN\src\Simage

                File destDir = new File(simagePath);
                if (!destDir.exists()) {
                    destDir.mkdir();
                }
                
                 File destination = new File(destDir, img_name);

                System.out.println("Copying to: " + destination.getAbsolutePath());

                Files.copy(file.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                
                }catch(Exception ex)
                 {JOptionPane.showMessageDialog(this, ex.getMessage());
            System.err.println(ex.getMessage());}
         }


        //input from user
        String food_id = this.food_id.getText().trim();
        String emp_id = this.emp_id.getSelectedItem().toString();
        String food_name = this.food_name.getText().trim();
        String food_price = this.food_price.getText().trim();
        String food_stock = this.food_stock.getText().trim();
        String food_image = this.food_image.getText().trim();
         String food_detail = this.food_detail.getText().trim();
        // idt
        SimpleDateFormat frt = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
        Date dt = new Date();
        String idt = frt.format(dt);

        // validate
        if(food_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter id----"); return;}
        if(!REGEX.Fid_validate(food_id)){
            JOptionPane.showMessageDialog(this, "Id not in format - f1 - min 2 chars");
            return;}
         if(emp_id.contains("-id-")){JOptionPane.showMessageDialog(this, "enter emp id----"); return;}
        if(food_name.isEmpty()){JOptionPane.showMessageDialog(this, "enter name----"); return;}
        if(!REGEX.Name_validate(food_name)){
            JOptionPane.showMessageDialog(this, "NAME format - min 2 chars");
            return;}
        
        if(food_price.isEmpty()){JOptionPane.showMessageDialog(this, "enter food_price----"); return;}
        if(!REGEX.Number_validate(food_price)){
            JOptionPane.showMessageDialog(this, "Number only");
            return;}
        if(food_stock.isEmpty()){JOptionPane.showMessageDialog(this, "enter food_stock----"); return;}
        if(!REGEX.Number_validate(food_stock)){
            JOptionPane.showMessageDialog(this, "Number only");
            return;}
        if(food_image.isEmpty()){JOptionPane.showMessageDialog(this, "enter food_image----"); return;}
        if(food_detail.isEmpty()){JOptionPane.showMessageDialog(this, "enter food_detail----"); return;}

        // store in db - insert - c
        try(Connection con = JDBC.Conn()){
            String sql = "sp_food_ins ?,?,?,?,?,?,?,?,?";
            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, food_id);
            cs.setString(2, emp_id);
            cs.setString(3, food_name);
            cs.setString(4, food_price);
            cs.setString(5, food_stock);
            cs.setString(6, food_image);
            cs.setString(7, food_detail);
            cs.setString(8, idt);
            cs.registerOutParameter(9, Types.VARCHAR);
            cs.execute();
            String res = cs.getString(9);
            JOptionPane.showMessageDialog(this, res);
            System.out.println(res);
                        Get();
            Refresh();
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
            System.err.println(ex.getMessage());}
    }//GEN-LAST:event_addActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
         //input from user
        String food_id = this.food_id.getText().trim();
        // validate
         if(food_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter id----"); return;}
       if(!REGEX.Fid_validate(food_id)){
            JOptionPane.showMessageDialog(this, "Id not in format - f1 - min 2 chars");
            return;}
       
       int res1 = JOptionPane.showConfirmDialog(this,
            "r u want to delete?",
            "DELETE",
            JOptionPane.YES_NO_OPTION);

        if(res1 != JOptionPane.YES_OPTION){return; }
       
        try(Connection con = JDBC.Conn()){
            String sql = "sp_food_del ?,?";
            CallableStatement cs = con.prepareCall(sql);
            // input
            cs.setString(1, food_id);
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
       
          JFileChooser   jFileChooser  = new JFileChooser();
        jFileChooser.setDialogTitle("SELECT IMAGE");
         FileNameExtensionFilter imageFilter = new FileNameExtensionFilter(
                "Image Files", "jpg", "jpeg", "png", "gif", "bmp");
         jFileChooser.setFileFilter(imageFilter);

         int res1 = jFileChooser.showOpenDialog(this);
         if(res1== JFileChooser.APPROVE_OPTION){
         
             File file = jFileChooser.getSelectedFile();
             
             ImageIcon icon = new ImageIcon(new ImageIcon(file.getAbsolutePath())
                    .getImage().getScaledInstance(food_image_full.getWidth(), food_image_full.getHeight(),
                            Image.SCALE_SMOOTH));
            food_image_full.setIcon(icon);
            
            String img_name = file.getName();
             food_image.setText(img_name);
             
                try {
                    
                    String projectPath = System.getProperty("user.dir");
                String simagePath = projectPath + "\\src\\Simage";
//                D:\javaWorkSpace\ABC_FOOD_APP_EVN\src\Simage

                File destDir = new File(simagePath);
                if (!destDir.exists()) {
                    destDir.mkdir();
                }
                
                 File destination = new File(destDir, img_name);

                System.out.println("Copying to: " + destination.getAbsolutePath());

                Files.copy(file.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                
                }catch(Exception ex)
                 {JOptionPane.showMessageDialog(this, ex.getMessage());
            System.err.println(ex.getMessage());}
         }


        //input from user
        String food_id = this.food_id.getText().trim();
        String emp_id = this.emp_id.getSelectedItem().toString();
        String food_name = this.food_name.getText().trim();
        String food_price = this.food_price.getText().trim();
        String food_stock = this.food_stock.getText().trim();
        String food_image = this.food_image.getText().trim();
         String food_detail = this.food_detail.getText().trim();
        // idt
        SimpleDateFormat frt = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
        Date dt = new Date();
        String idt = frt.format(dt);

        // validate
        if(food_id.isEmpty()){JOptionPane.showMessageDialog(this, "enter id----"); return;}
        if(!REGEX.Fid_validate(food_id)){
            JOptionPane.showMessageDialog(this, "Id not in format - f1 - min 2 chars");
            return;}
         if(emp_id.contains("-id-")){JOptionPane.showMessageDialog(this, "enter emp id----"); return;}
        if(food_name.isEmpty()){JOptionPane.showMessageDialog(this, "enter name----"); return;}
        if(!REGEX.Name_validate(food_name)){
            JOptionPane.showMessageDialog(this, "NAME format - min 2 chars");
            return;}
        
        if(food_price.isEmpty()){JOptionPane.showMessageDialog(this, "enter food_price----"); return;}
        if(!REGEX.Number_validate(food_price)){
            JOptionPane.showMessageDialog(this, "Number only");
            return;}
        if(food_stock.isEmpty()){JOptionPane.showMessageDialog(this, "enter food_stock----"); return;}
        if(!REGEX.Number_validate(food_stock)){
            JOptionPane.showMessageDialog(this, "Number only");
            return;}
        if(food_image.isEmpty()){JOptionPane.showMessageDialog(this, "enter food_image----"); return;}
        if(food_detail.isEmpty()){JOptionPane.showMessageDialog(this, "enter food_detail----"); return;}

        // store in db - insert - c
        try(Connection con = JDBC.Conn()){
            String sql = "sp_food_upd ?,?,?,?,?,?,?,?,?";
            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, food_id);
            cs.setString(2, emp_id);
            cs.setString(3, food_name);
            cs.setString(4, food_price);
            cs.setString(5, food_stock);
            cs.setString(6, food_image);
            cs.setString(7, food_detail);
            cs.setString(8, idt);
            cs.registerOutParameter(9, Types.VARCHAR);
            cs.execute();
            String res = cs.getString(9);
            JOptionPane.showMessageDialog(this, res);
            System.out.println(res);
                        Get();
            Refresh();
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
            System.err.println(ex.getMessage());}
        
    }//GEN-LAST:event_editActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FOOD().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton add;
    private javax.swing.JButton clear;
    private javax.swing.JButton delete;
    private javax.swing.JButton edit;
    private javax.swing.JComboBox<String> emp_id;
    private javax.swing.JButton exit;
    private javax.swing.JTextArea food_detail;
    private javax.swing.JTextField food_id;
    private javax.swing.JLabel food_image;
    private javax.swing.JLabel food_image_full;
    private javax.swing.JTextField food_name;
    private javax.swing.JTextField food_price;
    private javax.swing.JTextField food_stock;
    private javax.swing.JButton get;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbl;
    // End of variables declaration//GEN-END:variables
}
