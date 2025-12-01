
package ABC_FOOD_APP_EVN;
import PS.*;
import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class DASH extends javax.swing.JFrame {

   
    public DASH() {
        initComponents();
        Img();
        Count_emp_food_cus();
    }
    
    public void Count_emp_food_cus(){
    
        try(Connection con = JDBC.Conn()){
            String sql = "SELECT emp_role AS Role, COUNT(*) AS Count FROM tbl_emp GROUP BY emp_role";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            DefaultTableModel model = new DefaultTableModel(new Object[]{"ROLE","COUNT"}, 0);
            
            while(rs.next()){
            String role = rs.getString("Role");
            int count = rs.getInt("Count");
            model.addRow(new Object[]{role,count});
            }
            tbl.setModel(model);
            rs.close();
            ps.close();
            
             String sp1 = "SELECT COUNT(*) AS Count FROM tbl_cus";
        PreparedStatement ps1 = con.prepareStatement(sp1);
        ResultSet rs1 = ps1.executeQuery();
        
        if(rs1.next()){
        int count = rs1.getInt("Count");
        ccount.setText(String.valueOf(count));
        }
        rs1.close();
        ps1.close();
        
         String sp2 = "SELECT COUNT(*) AS Count FROM tbl_food";
        PreparedStatement ps2 = con.prepareStatement(sp2);
        ResultSet rs2 = ps2.executeQuery();
        
        if(rs2.next()){
        int count = rs2.getInt("Count");
        fcount.setText(String.valueOf(count));
        }    
        }
        catch(Exception ex)
        {JOptionPane.showMessageDialog(this, ex.getMessage());
        System.err.println(ex.getMessage());}
        
    }

     public void Img(){
          ImageIcon icon = new ImageIcon(getClass().getResource("/Pimage/exit.png"));
        Image image = icon.getImage().getScaledInstance(exit.getWidth(), exit.getHeight(), 
                Image.SCALE_SMOOTH);
    exit.setIcon(new ImageIcon(image));
    
    ImageIcon icon1 = new ImageIcon(getClass().getResource("/Pimage/tot_emp.jpg"));
        Image image1 = icon1.getImage().getScaledInstance(emp.getWidth(), emp.getHeight(), 
                Image.SCALE_SMOOTH);
    emp.setIcon(new ImageIcon(image1));
    
    ImageIcon icon2 = new ImageIcon(getClass().getResource("/Pimage/allcus.jpg"));
        Image image2 = icon2.getImage().getScaledInstance(cus.getWidth(), cus.getHeight(), 
                Image.SCALE_SMOOTH);
    cus.setIcon(new ImageIcon(image2));
    
    ImageIcon icon3 = new ImageIcon(getClass().getResource("/Pimage/food.jpg"));
        Image image3 = icon3.getImage().getScaledInstance(food.getWidth(), food.getHeight(), 
                Image.SCALE_SMOOTH);
    food.setIcon(new ImageIcon(image3));
    
    ImageIcon icon4 = new ImageIcon(getClass().getResource("/Pimage/bill.jpg"));
        Image image4 = icon4.getImage().getScaledInstance(bill.getWidth(), bill.getHeight(), 
                Image.SCALE_SMOOTH);
    bill.setIcon(new ImageIcon(image4));
    
//    ImageIcon icon5 = new ImageIcon(getClass().getResource("/Pimage/1.jpg"));
//        Image image5 = icon5.getImage().getScaledInstance(bg.getWidth(), bg.getHeight(), 
//                Image.SCALE_SMOOTH);
//    bg.setIcon(new ImageIcon(image5));
     }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fcount = new javax.swing.JLabel();
        exit = new javax.swing.JButton();
        bill = new javax.swing.JLabel();
        emp = new javax.swing.JLabel();
        cus = new javax.swing.JLabel();
        food = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        ccount = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("DASH WIN");
        setMaximumSize(new java.awt.Dimension(600, 500));
        setMinimumSize(new java.awt.Dimension(600, 500));
        setPreferredSize(new java.awt.Dimension(600, 500));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        fcount.setBackground(new java.awt.Color(204, 255, 204));
        fcount.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        fcount.setForeground(new java.awt.Color(204, 204, 0));
        fcount.setText("fcount");
        getContentPane().add(fcount, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 410, 140, -1));

        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        getContentPane().add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 20, 50, 30));

        bill.setText("bill");
        bill.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                billMouseClicked(evt);
            }
        });
        getContentPane().add(bill, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 130, 60, 60));

        emp.setText("emp");
        emp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                empMouseClicked(evt);
            }
        });
        getContentPane().add(emp, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, 60, 60));

        cus.setText("cus");
        cus.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cusMouseClicked(evt);
            }
        });
        getContentPane().add(cus, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 130, 60, 60));

        food.setText("food");
        food.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                foodMouseClicked(evt);
            }
        });
        getContentPane().add(food, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 130, 60, 60));

        tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbl);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 330, 230, 80));

        jLabel2.setBackground(new java.awt.Color(204, 255, 204));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 0));
        jLabel2.setText("ABC FOODS -DASH WIN");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, 280, -1));

        jLabel3.setBackground(new java.awt.Color(204, 255, 204));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 204, 0));
        jLabel3.setText("EMPLOYEE");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 280, 140, -1));

        jLabel4.setBackground(new java.awt.Color(204, 255, 204));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 204, 0));
        jLabel4.setText("CUSTOMER");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 250, 140, -1));

        ccount.setBackground(new java.awt.Color(204, 255, 204));
        ccount.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        ccount.setForeground(new java.awt.Color(204, 204, 0));
        ccount.setText("ccount");
        getContentPane().add(ccount, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 300, 140, -1));

        jLabel7.setBackground(new java.awt.Color(204, 255, 204));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(204, 204, 0));
        jLabel7.setText("FOOD ITEMS");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 360, 150, -1));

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

    private void empMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_empMouseClicked
        this.setVisible(false);
            new EMPLOYEE().setVisible(true);
    }//GEN-LAST:event_empMouseClicked

    private void cusMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cusMouseClicked
        this.setVisible(false);
            new CUSTOMER().setVisible(true);    }//GEN-LAST:event_cusMouseClicked

    private void foodMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_foodMouseClicked
this.setVisible(false);
            new FOOD().setVisible(true);    }//GEN-LAST:event_foodMouseClicked

    private void billMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_billMouseClicked
        this.setVisible(false);
            new BILL().setVisible(true);
    }//GEN-LAST:event_billMouseClicked

    
    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DASH().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bill;
    private javax.swing.JLabel ccount;
    private javax.swing.JLabel cus;
    private javax.swing.JLabel emp;
    private javax.swing.JButton exit;
    private javax.swing.JLabel fcount;
    private javax.swing.JLabel food;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbl;
    // End of variables declaration//GEN-END:variables
}
