
package ABC_FOOD_APP_EVN;

import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;


public class HOME extends javax.swing.JFrame {

   
    public HOME() {
        initComponents();
        Img();
        DT();
    }

    public void DT(){
    Date dt = new Date();
        SimpleDateFormat frt_date = new SimpleDateFormat("yyyy-MM-dd");
       
        String date1 = frt_date.format(dt);
        date.setText(date1);
 
        Timer timer = new Timer(1000,e->{
         SimpleDateFormat frt_time = new SimpleDateFormat("hh:mm:ss a");
         String time1 = frt_time.format(new Date());
          time.setText(time1);
//           System.out.println(time1);
        });
        timer.start();
    }
    public void Img(){
//        "D:\javaWorkSpace\ABC_FOOD_APP_EVN\src\Pimage\1.jpg"
        ImageIcon icon = new ImageIcon(getClass().getResource("/Pimage/1.jpg"));
        Image image = icon.getImage().getScaledInstance(img.getWidth(), img.getHeight(), 
                Image.SCALE_SMOOTH);
    img.setIcon(new ImageIcon(image));
    
     ImageIcon icon1 = new ImageIcon(getClass().getResource("/Pimage/abc_food_rest.jpg"));
        Image image1 = icon1.getImage().getScaledInstance(img1.getWidth(), img1.getHeight(), 
                Image.SCALE_SMOOTH);
    img1.setIcon(new ImageIcon(image1));
    
    ImageIcon icon2 = new ImageIcon(getClass().getResource("/Pimage/power.png"));
        Image image2 = icon2.getImage().getScaledInstance(logout.getWidth(), logout.getHeight(), 
                Image.SCALE_SMOOTH);
    logout.setIcon(new ImageIcon(image2));
    
    ImageIcon icon3 = new ImageIcon(getClass().getResource("/Pimage/enter.png"));
        Image image3 = icon3.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        welcome.setIcon(new ImageIcon(image3));
        welcome.setHorizontalTextPosition(SwingConstants.RIGHT);
        welcome.setIconTextGap(10);
        
        ImageIcon icon4 = new ImageIcon(getClass().getResource("/Pimage/date_time.png"));
        Image image4 = icon4.getImage().getScaledInstance(dt.getWidth(), dt.getHeight(), 
                Image.SCALE_SMOOTH);
        dt.setIcon(new ImageIcon(image4));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        img1 = new javax.swing.JLabel();
        welcome = new javax.swing.JButton();
        logout = new javax.swing.JButton();
        signup = new javax.swing.JLabel();
        time = new javax.swing.JLabel();
        dt = new javax.swing.JLabel();
        date = new javax.swing.JLabel();
        img = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("HOME WIN");
        setMaximumSize(new java.awt.Dimension(650, 550));
        setMinimumSize(new java.awt.Dimension(650, 550));
        setPreferredSize(new java.awt.Dimension(650, 550));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 255, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 0));
        jLabel1.setText("ABC FOODS");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 30, -1, -1));

        img1.setText("img1");
        getContentPane().add(img1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 130, 350, 230));

        welcome.setBackground(new java.awt.Color(204, 204, 255));
        welcome.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        welcome.setForeground(new java.awt.Color(0, 0, 255));
        welcome.setText("WELCOME");
        welcome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                welcomeActionPerformed(evt);
            }
        });
        getContentPane().add(welcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 410, 170, 40));

        logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutActionPerformed(evt);
            }
        });
        getContentPane().add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 20, 40, 30));

        signup.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        signup.setText("R U HAVING ACCOUNT ? SIGNUP");
        signup.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                signupMouseClicked(evt);
            }
        });
        getContentPane().add(signup, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 480, -1, -1));

        time.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        time.setText("time");
        getContentPane().add(time, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 90, 20));

        dt.setText("dt");
        getContentPane().add(dt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 30));

        date.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        date.setText("date");
        getContentPane().add(date, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 90, 20));

        img.setMaximumSize(new java.awt.Dimension(400, 400));
        img.setMinimumSize(new java.awt.Dimension(400, 400));
        img.setPreferredSize(new java.awt.Dimension(400, 400));
        getContentPane().add(img, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 650, 550));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void welcomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_welcomeActionPerformed
        this.setVisible(false);
        new LOGIN().setVisible(true);
    }//GEN-LAST:event_welcomeActionPerformed

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
      
        int res = JOptionPane.showConfirmDialog(this, 
                "r u want to logout?", 
                "LOGOUT", 
                JOptionPane.YES_NO_OPTION);
        
        if(res == JOptionPane.YES_OPTION){
        this.dispose();}
    }//GEN-LAST:event_logoutActionPerformed

    private void signupMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signupMouseClicked
        new SIGNUP().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_signupMouseClicked

    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HOME().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel date;
    private javax.swing.JLabel dt;
    private javax.swing.JLabel img;
    private javax.swing.JLabel img1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton logout;
    private javax.swing.JLabel signup;
    private javax.swing.JLabel time;
    private javax.swing.JButton welcome;
    // End of variables declaration//GEN-END:variables
}
