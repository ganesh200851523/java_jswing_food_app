
package ABC_FOOD_APP_EVN;
import PS.*;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Image;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import java.sql.*;
import java.text.MessageFormat;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class BILL extends javax.swing.JFrame {

    
    public BILL() {
        initComponents();
        Img();
        Get_emp();
        Get_food();
        DT();
    }

    public void DT(){
    Date dt = new Date();
        SimpleDateFormat frt_date = new SimpleDateFormat("yyyy-MM-dd");
       
        String date1 = frt_date.format(dt);
        date.setText(date1); 
    }
    
    public void Get_emp(){
    
    try(Connection con = JDBC.Conn()){
            String sp = "SELECT * FROM tbl_emp";
        PreparedStatement ps = con.prepareStatement(sp);
        ResultSet rs = ps.executeQuery();
      emp_id.addItem("-id-");
        while(rs.next()){
        String emp_id = rs.getString("emp_id");
       this.emp_id.addItem(emp_id);
        }
         }
         catch(Exception e){
        JOptionPane.showMessageDialog(this, e.getMessage());
        System.err.println(e.getMessage());}
    
    }
    
     public void Get_food(){
    
    try(Connection con = JDBC.Conn()){
            String sp = "SELECT * FROM tbl_food";
        PreparedStatement ps = con.prepareStatement(sp);
        ResultSet rs = ps.executeQuery();
      food_id.addItem("-id-");
        while(rs.next()){
        String food_id = rs.getString("food_id");
       this.food_id.addItem(food_id);
        }
         }
         catch(Exception e){
        JOptionPane.showMessageDialog(this, e.getMessage());
        System.err.println(e.getMessage());}
    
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
        emp_name = new javax.swing.JLabel();
        food_qty = new javax.swing.JTextField();
        food_clear = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        date = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        cus_cell = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cus_id = new javax.swing.JLabel();
        cus_name = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        food_name = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        food_price = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        food_stock = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        food_tot = new javax.swing.JLabel();
        g_tot = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        bill = new javax.swing.JButton();
        get = new javax.swing.JButton();
        print = new javax.swing.JButton();
        pdf = new javax.swing.JButton();
        food_id = new javax.swing.JComboBox<>();
        emp_id = new javax.swing.JComboBox<>();
        clear1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("BILL WIN");
        setMinimumSize(new java.awt.Dimension(800, 550));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 255, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 0));
        jLabel1.setText("ABC FOODS - BILLING");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, 280, -1));

        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        getContentPane().add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 10, 50, 30));

        tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbl);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 150, 390, 230));

        emp_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        emp_name.setText("emp_name");
        getContentPane().add(emp_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 90, 90, -1));

        food_qty.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        food_qty.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                food_qtyFocusLost(evt);
            }
        });
        food_qty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                food_qtyActionPerformed(evt);
            }
        });
        getContentPane().add(food_qty, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 310, 160, -1));

        food_clear.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        food_clear.setText("FOOD CLEAR");
        food_clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                food_clearActionPerformed(evt);
            }
        });
        getContentPane().add(food_clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 440, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("EMP ID");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("DATE");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, -1));

        date.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        date.setText("date");
        getContentPane().add(date, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 110, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("CUS CELL");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 60, -1, -1));

        cus_cell.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cus_cell.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                cus_cellFocusLost(evt);
            }
        });
        getContentPane().add(cus_cell, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 60, 190, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("CUS NAME");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 100, -1, -1));

        cus_id.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cus_id.setText("cus_id");
        getContentPane().add(cus_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 100, 90, -1));

        cus_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cus_name.setText("cus_name");
        getContentPane().add(cus_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 100, 150, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("FOOD ID");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("FOOD NAME");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 200, -1, -1));

        food_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        food_name.setText("food_name");
        getContentPane().add(food_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 200, 150, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("FOOD PRICE");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, -1, -1));

        food_price.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        food_price.setText("food_price");
        getContentPane().add(food_price, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 240, 150, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("FOOD QTY");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, -1, -1));

        food_stock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        food_stock.setText("food_stock");
        getContentPane().add(food_stock, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 280, 150, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setText("FOOD STOCK");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, -1, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("FOOD TOTAL");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, -1, -1));

        food_tot.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        food_tot.setText("food_tot");
        getContentPane().add(food_tot, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 350, 150, -1));

        g_tot.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        g_tot.setText("g_tot");
        getContentPane().add(g_tot, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 390, 130, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setText("GRAND TOTAL");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, -1, -1));

        bill.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bill.setText("BILL");
        bill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                billActionPerformed(evt);
            }
        });
        getContentPane().add(bill, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 440, -1, -1));

        get.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        get.setText("GET");
        get.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                getActionPerformed(evt);
            }
        });
        getContentPane().add(get, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 440, -1, -1));

        print.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        print.setText("PRINT");
        print.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printActionPerformed(evt);
            }
        });
        getContentPane().add(print, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 440, -1, -1));

        pdf.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        pdf.setText("PDF");
        pdf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pdfActionPerformed(evt);
            }
        });
        getContentPane().add(pdf, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 440, -1, -1));

        food_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                food_idActionPerformed(evt);
            }
        });
        getContentPane().add(food_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 90, -1));

        emp_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emp_idActionPerformed(evt);
            }
        });
        getContentPane().add(emp_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 90, 90, -1));

        clear1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        clear1.setText("CLEAR");
        clear1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear1ActionPerformed(evt);
            }
        });
        getContentPane().add(clear1, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 440, -1, -1));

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

    private void food_qtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_food_qtyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_food_qtyActionPerformed

    private void emp_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emp_idActionPerformed
         try(Connection con = JDBC.Conn()){
             String emp_id = this.emp_id.getSelectedItem().toString();
            String sp = "SELECT * FROM tbl_emp WHERE emp_id=?";
        PreparedStatement ps = con.prepareStatement(sp);
        ps.setString(1, emp_id);
        ResultSet rs = ps.executeQuery();
     
        if(rs.next()){
        String emp_name = rs.getString("emp_name");
       this.emp_name.setText(emp_name);
        }
         }
         catch(Exception e){
        JOptionPane.showMessageDialog(this, e.getMessage());
        System.err.println(e.getMessage());}
    }//GEN-LAST:event_emp_idActionPerformed

    private void food_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_food_idActionPerformed
       try(Connection con = JDBC.Conn()){
             String food_id = this.food_id.getSelectedItem().toString();
            String sp = "SELECT * FROM tbl_food WHERE food_id=?";
        PreparedStatement ps = con.prepareStatement(sp);
        ps.setString(1, food_id);
        ResultSet rs = ps.executeQuery();
     
        if(rs.next()){
        String food_name = rs.getString("food_name");
       this.food_name.setText(food_name);
       String food_price = rs.getString("food_price");
       this.food_price.setText(food_price);
       String food_stock = rs.getString("food_stock");
       this.food_stock.setText(food_stock);
        }
         }
         catch(Exception e){
        JOptionPane.showMessageDialog(this, e.getMessage());
        System.err.println(e.getMessage());}
    }//GEN-LAST:event_food_idActionPerformed

    private void cus_cellFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_cus_cellFocusLost
         try(Connection con = JDBC.Conn()){
             String cus_cell = this.cus_cell.getText().trim();
            String sp = "SELECT * FROM tbl_cus WHERE cus_cell=?";
        PreparedStatement ps = con.prepareStatement(sp);
        ps.setString(1, cus_cell);
        ResultSet rs = ps.executeQuery();
     
        if(rs.next()){
        String cus_name = rs.getString("cus_name");
       this.cus_name.setText(cus_name);
       String cus_id = rs.getString("cus_id");
       this.cus_id.setText(cus_id);
        }
         }
         catch(Exception e){
        JOptionPane.showMessageDialog(this, e.getMessage());
        System.err.println(e.getMessage());}
    }//GEN-LAST:event_cus_cellFocusLost

    private void food_qtyFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_food_qtyFocusLost
       String food_price = this.food_price.getText().trim();
       String food_stock = this.food_stock.getText().trim();
       String food_qty = this.food_qty.getText().trim();
       
        if(food_qty.isEmpty()){JOptionPane.showMessageDialog(this, "enter qty----"); return;}
        if(!REGEX.Number_validate(food_qty)){
            JOptionPane.showMessageDialog(this, "qty must be a number");
            return;}
       
       double food_price_num = Double.parseDouble(food_price);
       int food_stock_num = Integer.parseInt(food_stock);
       int food_qty_num = Integer.parseInt(food_qty);
       
       if(food_qty_num > food_stock_num)
       {JOptionPane.showMessageDialog(this, "QTY is greater than STK---"); return;}
       
       double food_tot_num = food_qty_num * food_price_num;
       
       this.food_tot.setText(String.valueOf(food_tot_num));
       
       
    }//GEN-LAST:event_food_qtyFocusLost

    private void billActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_billActionPerformed
      
        String food_id = this.food_id.getSelectedItem().toString();
    String emp_id = this.emp_id.getSelectedItem().toString();
    String cus_id = this.cus_id.getText().trim();
    String food_qty = this.food_qty.getText().trim();
    String food_tot = this.food_tot.getText().trim();
    String date = new SimpleDateFormat("yyyy-MM-dd")
            .format(new java.util.Date()); 
    String time = new SimpleDateFormat("HH:mm:ss")
            .format(new java.util.Date());  
    
     if (food_id.contains("-id-") || "-id-".equals(emp_id) || 
             food_qty.isEmpty() || cus_id.contains("cus_id")) {
        JOptionPane.showMessageDialog(this, "DETAILS NEEDED----");
        return;
    }
        
     try(Connection con = JDBC.Conn()){
             // bill insert tbl_bill
            String sp1 = "sp_bill_ins ?,?,?,?,?,?,?,?";
        CallableStatement cs1 = con.prepareCall(sp1);
        cs1.setString(1, emp_id);
        cs1.setString(2, cus_id);
        cs1.setString(3, food_id);
        cs1.setString(4, food_qty);
        cs1.setString(5, food_tot);
        cs1.setString(6, date);
        cs1.setString(7, time);
        cs1.registerOutParameter(8, Types.VARCHAR);
        cs1.execute();
        String result = cs1.getString(8);
        JOptionPane.showMessageDialog(this, result);
       cs1.close();
       
       // grand total 
        String sp2 = "sp_bill_total ?,?";
        CallableStatement cs2 = con.prepareCall(sp2);
        cs2.setString(1, cus_id);
        cs2.registerOutParameter(2, Types.VARCHAR);
        ResultSet rs = cs2.executeQuery();
        
        if(rs.next())
        {double total = rs.getDouble("total");
        this.g_tot.setText(String.valueOf(total)); }
        
        String result1 = cs2.getString(2);
        JOptionPane.showMessageDialog(this, result1);
       cs2.close();
       
       // stock update
       String sp3 = "sp_food_stock ?,?,?";
        CallableStatement cs3 = con.prepareCall(sp3);
        cs3.setString(1, food_id);
         cs3.setString(2, food_qty);
        cs3.registerOutParameter(3, Types.VARCHAR);
        cs3.execute();
        String result3 = cs3.getString(3);
        JOptionPane.showMessageDialog(this, result3);
        this.food_stock.setText(result3);
       cs3.close();
       
        // tbl update food items
        
         DefaultTableModel model = new DefaultTableModel(
    new Object[]{"S.No.","Product Name","Price","Quantity","Total"}, 0
);
        
       String sp4 = "sp_bill_detail ?,?";
        CallableStatement cs4 = con.prepareCall(sp4);
        cs4.setString(1, cus_id);
        cs4.registerOutParameter(2, Types.VARCHAR);
        cs4.execute();
        ResultSet r = cs4.getResultSet();
    int serialNo = 1;

    while (r.next()) {
        model.addRow(new Object[]{
            serialNo++,               
            r.getString("name"),       
            r.getString("price"),
            r.getString("qty"),
            r.getString("tot"),
        });
    }
    tbl.setModel(model);
        
        String result4 = cs4.getString(2);
        JOptionPane.showMessageDialog(this, result4);
       cs4.close();
       
         }
         catch(Exception e){
        JOptionPane.showMessageDialog(this, e.getMessage());
        System.err.println(e.getMessage());}
     
    }//GEN-LAST:event_billActionPerformed

    private void getActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_getActionPerformed
         
    String cus_id = this.cus_id.getText().trim();
    
    
     if (cus_id.contains("cus_id")) {
        JOptionPane.showMessageDialog(this, "eneter cus id----");
        return;
    }
        
     try(Connection con = JDBC.Conn()){
       
        // tbl update food items
        
         DefaultTableModel model = new DefaultTableModel(
    new Object[]{"S.No.","Product Name","Price","Quantity","Total"}, 0
);
        
       String sp4 = "sp_bill_detail ?,?";
        CallableStatement cs4 = con.prepareCall(sp4);
        cs4.setString(1, cus_id);
        cs4.registerOutParameter(2, Types.VARCHAR);
        cs4.execute();
        ResultSet r = cs4.getResultSet();
    int serialNo = 1;

    while (r.next()) {
        model.addRow(new Object[]{
            serialNo++,               
            r.getString("name"),       
            r.getString("price"),
            r.getString("qty"),
            r.getString("tot"),
        });
    }
    tbl.setModel(model);
        
        String result4 = cs4.getString(2);
        JOptionPane.showMessageDialog(this, result4);
       cs4.close();
       
       // grand total 
        String sp2 = "sp_bill_total ?,?";
        CallableStatement cs2 = con.prepareCall(sp2);
        cs2.setString(1, cus_id);
        cs2.registerOutParameter(2, Types.VARCHAR);
        ResultSet rs = cs2.executeQuery();
        
        if(rs.next())
        {double total = rs.getDouble("total");
        this.g_tot.setText(String.valueOf(total)); }
        
        String result1 = cs2.getString(2);
        JOptionPane.showMessageDialog(this, result1);
       cs2.close();
         }
         catch(Exception e){
        JOptionPane.showMessageDialog(this, e.getMessage());
        System.err.println(e.getMessage());}
     
    }//GEN-LAST:event_getActionPerformed

    private void food_clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_food_clearActionPerformed
        food_price.setText("");
        food_stock.setText("");
        food_name.setText("");
        food_qty.setText("");
        food_tot.setText("");
        food_id.setSelectedIndex(0);
                
    }//GEN-LAST:event_food_clearActionPerformed

    private void clear1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear1ActionPerformed
       this.setVisible(false);
        new BILL().setVisible(true);
    }//GEN-LAST:event_clear1ActionPerformed

    private void printActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printActionPerformed
       
        String cus_cell = this.cus_cell.getText().trim();
         if ( 
              cus_cell.isEmpty() ) {
        JOptionPane.showMessageDialog(this, "ENTER CELL NUMBER");
        return;
    }
         
         try{
             String gtotal = this.g_tot.getText();
            String name = this.cus_name.getText();
            String cell = this.cus_cell.getText();
             String date = new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
    String time = new SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
      MessageFormat header = new MessageFormat("ABC FOODS - BILL COPY "+date +"-"+time);
            
          MessageFormat footer = new MessageFormat("Grand Total: " + gtotal
          +" NAME: "+name+" Cell: "+cell);  
         
          PrinterJob tbl1 = PrinterJob.getPrinterJob(); 
          
          tbl1.setPrintable(tbl.getPrintable(JTable.PrintMode.FIT_WIDTH, 
                  header, footer));
          if (tbl1.printDialog()) {
            tbl1.print();
        }
      }
     catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
            System.err.println(e);
        }
        
    }//GEN-LAST:event_printActionPerformed

    private void pdfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pdfActionPerformed
        
        String customerName = cus_name.getText();  
    String customerPhone = cus_cell.getText(); 
    String gtotal = this.g_tot.getText();
     String date = new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
    String time = new SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
    
        String cus_cell = this.cus_cell.getText().trim();
         if ( 
              cus_cell.isEmpty() ) {
        JOptionPane.showMessageDialog(this, "ENTER CELL NUMBER");
        return;
    }
        
         
    
    Document document = new Document(PageSize.A4);
        
     try{
          String userHome = System.getProperty("user.home");
            String desktopPath = userHome + File.separator + "Desktop";
            String fileName = desktopPath + File.separator 
                    + customerPhone + ".pdf"; 
         
          PdfWriter.getInstance(document, new FileOutputStream(fileName));
        
         document.open();
         
         Paragraph company = new Paragraph("ABC FOODS",
        FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK));
          company.setAlignment(Element.ALIGN_CENTER);
         document.add(company);
         
         Paragraph msg = new Paragraph("Customer Bill Copy",
                    FontFactory.getFont(FontFactory.HELVETICA, 12));
            msg.setAlignment(Element.ALIGN_CENTER);
            document.add(msg);
            
          Paragraph msg1 = new Paragraph("\n\n");
            document.add(msg1);
            
            document.add(new Paragraph("Bill Date/Time : " + date + "-"+ time));
            document.add(new Paragraph("\n")); 
            
            document.add(new Paragraph("Customer Name : " + customerName));
            document.add(new Paragraph("Customer Phone: " + customerPhone));
            document.add(new Paragraph("\n"));
            
            TableModel model = tbl.getModel();
            
            PdfPTable pdfTable = new PdfPTable(model.getColumnCount());
            pdfTable.setWidthPercentage(100);
            
             for (int i = 0; i < model.getColumnCount(); i++) {
                PdfPCell cell = new PdfPCell(new Phrase(model.getColumnName(i),
                        FontFactory.getFont(FontFactory.HELVETICA_BOLD)));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                pdfTable.addCell(cell);
            }
            
              for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < model.getColumnCount(); j++) {
                    pdfTable.addCell(model.getValueAt(i, j).toString());
                }
            }
            
            document.add(pdfTable);
            
            document.add(new Paragraph("\nGrand Total: " + gtotal,
           FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.RED)));
            
             document.add(new Paragraph("\nThank you---- ",
           FontFactory.getFont(FontFactory.TIMES_BOLD, 10, BaseColor.GREEN)));
     
         document.close();
            
          JOptionPane.showMessageDialog(this, "PDF saved on Desktop as " 
                    + customerPhone + ".pdf");
            
     }
    catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
            System.err.println(e);
        }
    }//GEN-LAST:event_pdfActionPerformed

    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BILL().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bill;
    private javax.swing.JButton clear1;
    private javax.swing.JTextField cus_cell;
    private javax.swing.JLabel cus_id;
    private javax.swing.JLabel cus_name;
    private javax.swing.JLabel date;
    private javax.swing.JComboBox<String> emp_id;
    private javax.swing.JLabel emp_name;
    private javax.swing.JButton exit;
    private javax.swing.JButton food_clear;
    private javax.swing.JComboBox<String> food_id;
    private javax.swing.JLabel food_name;
    private javax.swing.JLabel food_price;
    private javax.swing.JTextField food_qty;
    private javax.swing.JLabel food_stock;
    private javax.swing.JLabel food_tot;
    private javax.swing.JLabel g_tot;
    private javax.swing.JButton get;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton pdf;
    private javax.swing.JButton print;
    private javax.swing.JTable tbl;
    // End of variables declaration//GEN-END:variables
}
