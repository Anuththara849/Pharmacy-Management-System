
package pharmacy.management.system.login;

import code.DBpharmacy;
import com.sun.glass.events.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import net.proteanit.sql.DbUtils;

/**
 *
 * @author Hp
 */
public class suplayerpage extends javax.swing.JFrame {
    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs= null;
  
    public suplayerpage() {
        initComponents();
        conn = DBpharmacy.connect();
       tableload();
    }
    public void tableload(){
        try {
            String sql=("SELECT * from suplayerpage");
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();  // No need to pass sql again
            table2.setModel(DbUtils.resultSetToTableModel(rs));
                   
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e);
        }
    }
private boolean validateInputs() {
        String sname = snamebox.getText().trim();
        String snumber = spnumberbox.getText().trim();
        String saddress = saddressbox.getText().trim();
        String amountStr = amountbox.getText().trim();

        if (sname.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Supplier Name cannot be empty.");
            return false;
        }

        if (snumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Supplier Phone Number cannot be empty.");
            return false;
        }

        if (!snumber.matches("\\d{10}")) { // exactly 10 digits
            JOptionPane.showMessageDialog(this, "Supplier Phone Number must be exactly 10 digits.");
            return false;
        }

        if (saddress.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Supplier Address cannot be empty.");
            return false;
        }

        if (amountStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Monthly Invoice Amount cannot be empty.");
            return false;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount < 0) {
                JOptionPane.showMessageDialog(this, "Monthly Invoice Amount cannot be negative.");
                return false;
            }
            if (!amountStr.matches("\\d+(\\.\\d{1,2})?")) {
        JOptionPane.showMessageDialog(this, "Amount must be a number with up to two decimal places.");
        return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Monthly Invoice Amount must be a valid number.");
            return false;
        }

        return true;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        searchbox = new javax.swing.JTextField();
        sidbox = new javax.swing.JTextField();
        snamebox = new javax.swing.JTextField();
        amountbox = new javax.swing.JTextField();
        saddressbox = new javax.swing.JTextField();
        spnumberbox = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table2 = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 0, 0));
        jLabel1.setText("Suplayer Page");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 20, 230, 60));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 0, 204));
        jLabel2.setText("Search:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 110, -1, -1));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 0, 204));
        jLabel3.setText("Suplayer ID:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 170, -1, -1));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 0, 204));
        jLabel4.setText("Suplayer Name:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, -1));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 0, 204));
        jLabel5.setText("Suplayer P.Number:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 100, -1, -1));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 0, 204));
        jLabel6.setText("Suplayer  Address:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 160, -1, -1));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 204));
        jLabel7.setText("Monthly Invoice Amount Rs:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 220, -1, -1));

        searchbox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        searchbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchboxActionPerformed(evt);
            }
        });
        searchbox.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchboxKeyReleased(evt);
            }
        });
        getContentPane().add(searchbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 110, 200, 40));

        sidbox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        getContentPane().add(sidbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 175, 140, 40));

        snamebox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        snamebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                snameboxActionPerformed(evt);
            }
        });
        getContentPane().add(snamebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 230, 140, 40));

        amountbox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        amountbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                amountboxActionPerformed(evt);
            }
        });
        amountbox.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                amountboxKeyPressed(evt);
            }
        });
        getContentPane().add(amountbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 220, 220, 40));

        saddressbox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        saddressbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saddressboxActionPerformed(evt);
            }
        });
        getContentPane().add(saddressbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 160, 220, 40));

        spnumberbox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        spnumberbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                spnumberboxActionPerformed(evt);
            }
        });
        spnumberbox.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                spnumberboxKeyPressed(evt);
            }
        });
        getContentPane().add(spnumberbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 100, 220, 40));

        jButton1.setBackground(new java.awt.Color(102, 255, 102));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton1.setText("Insert");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 350, 130, -1));

        jButton2.setBackground(new java.awt.Color(102, 255, 102));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton2.setText("Up - date");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 400, -1, -1));

        jButton3.setBackground(new java.awt.Color(102, 255, 102));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 450, 130, -1));

        jButton4.setBackground(new java.awt.Color(102, 255, 102));
        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton4.setText("Clear Data");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 500, 150, -1));

        table2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        table2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "sid", "sname", "snumber", "saddress", "amount"
            }
        ));
        table2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                table2MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table2);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 320, 680, 310));

        jButton5.setBackground(new java.awt.Color(102, 255, 102));
        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton5.setText("Back");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 550, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/16.jpeg"))); // NOI18N
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-420, -10, 1830, 770));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
                                        
    
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
  int selectedIndex = table2.getSelectedRow();
if (selectedIndex != -1) {
    String sname = snamebox.getText();
    int snumber = Integer.parseInt(spnumberbox.getText());
    String saddress = saddressbox.getText();
     double amount = Double.parseDouble(amountbox.getText());
     


    // Update table row values
    table2.setValueAt(sname, selectedIndex, 1);
    table2.setValueAt(snumber, selectedIndex, 2);
    table2.setValueAt(saddress, selectedIndex, 3);
    table2.setValueAt(amount, selectedIndex, 4);

    JOptionPane.showMessageDialog(this, "Update Successfully..");
    sidbox.setText("");
    snamebox.setText("");
    spnumberbox.setText("");
    saddressbox.setText("");
    amountbox.setText("");
    

}  else{
        if(table2.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Table is Empty..");
        }else{
            JOptionPane.showMessageDialog(this,"Please select single Row For Update..");
           } 
   }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    if (!validateInputs()) { 
            return; // stop if validation fails
        }
    String sname = snamebox.getText();
    int snumber = Integer.parseInt(spnumberbox.getText());
    String saddress = saddressbox.getText();
    double amount   = Double.parseDouble(amountbox.getText());
       
        try {
        String sql="INSERT INTO suplayerpage(sname,snumber,saddress,amount)VALUES( '"+sname+"','"+snumber+"','"+saddress+"','"+amount+"')";
        pst=conn.prepareStatement(sql);
        pst.execute();
        // Shows success message, clears fields, reloads table
        JOptionPane.showMessageDialog(null,"Your data is submitted");
       
    sidbox.setText("");
    snamebox.setText("");
    spnumberbox.setText("");
    saddressbox.setText("");
    amountbox.setText("");        
           } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
         tableload();                                         
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
         DefaultTableModel tblModel = (DefaultTableModel) table2.getModel();
    int selectedIndex = table2.getSelectedRow();

    if (selectedIndex != -1) {
        // Assuming column 0 contains the suplayer ID
        String suplayerid = table2.getValueAt(selectedIndex, 0).toString();

        try {
            String sql = "DELETE FROM suplayerpage WHERE sid = ?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, suplayerid);
            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                tblModel.removeRow(selectedIndex);  // Remove from JTable
                JOptionPane.showMessageDialog(this, "Row Deleted Successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete row from database.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        // Clear input fields
    sidbox.setText("");
    snamebox.setText("");
    spnumberbox.setText("");
    saddressbox.setText("");
    amountbox.setText("");
    
   } else {
        if (table2.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Table is Empty.");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a single row to delete.");
        }}
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
    
    snamebox.setText("");
    spnumberbox.setText("");
    saddressbox.setText("");
    amountbox.setText("");
    
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        Managerpage mpage=new Managerpage();
        mpage.setVisible(true);
        dispose();
           
    }//GEN-LAST:event_jButton5ActionPerformed

    private void searchboxKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchboxKeyReleased
       String searchText = searchbox.getText().toLowerCase();
        DefaultTableModel model = (DefaultTableModel) table2.getModel();
        TableRowSorter<DefaultTableModel> tr = new TableRowSorter<>(model);
        table2.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter("(?i)" + searchText)); // Case-insensitive search                                     // TODO add your handling code here:
    }//GEN-LAST:event_searchboxKeyReleased

    private void table2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table2MouseClicked
       int selectedIndex = table2.getSelectedRow();
    
    if (selectedIndex != -1) {
      sidbox.setText(table2.getValueAt(selectedIndex, 0).toString());
      snamebox.setText(table2.getValueAt(selectedIndex, 1).toString());
      spnumberbox.setText(table2.getValueAt(selectedIndex, 2).toString());
      saddressbox.setText(table2.getValueAt(selectedIndex, 3).toString());
      amountbox.setText(table2.getValueAt(selectedIndex, 4).toString());
      }                    
    }//GEN-LAST:event_table2MouseClicked

    private void snameboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_snameboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_snameboxActionPerformed

    private void spnumberboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_spnumberboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_spnumberboxActionPerformed

    private void saddressboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saddressboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_saddressboxActionPerformed

    private void amountboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_amountboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_amountboxActionPerformed

    private void spnumberboxKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_spnumberboxKeyPressed
        String snumber=spnumberbox.getText();
        int length = snumber.length();
        char c =evt.getKeyChar();
        if (Character.isDigit(c)){
            if(length<10){
                //editable true
                spnumberbox.setEditable(true);
            }else{
                //not editable if length more than 10 digits
                spnumberbox.setEditable(false);  
            }
        }else{
            //ow allo keys 'back space' and 'delete' for edit
            if (evt.getExtendedKeyCode() == KeyEvent.VK_BACKSPACE || evt.getExtendedKeyCode() == KeyEvent.VK_DELETE) {
            spnumberbox.setEditable(true);
        } else {
            spnumberbox.setEditable(false);
        }
    }
    }//GEN-LAST:event_spnumberboxKeyPressed

    private void amountboxKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_amountboxKeyPressed
    
                     
    }//GEN-LAST:event_amountboxKeyPressed

    private void searchboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchboxActionPerformed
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
            java.util.logging.Logger.getLogger(suplayerpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(suplayerpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(suplayerpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(suplayerpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
           java.awt.EventQueue.invokeLater(() -> {
            new suplayerpage().setVisible(true);
        });
    }  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField amountbox;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField saddressbox;
    private javax.swing.JTextField searchbox;
    private javax.swing.JTextField sidbox;
    private javax.swing.JTextField snamebox;
    private javax.swing.JTextField spnumberbox;
    private javax.swing.JTable table2;
    // End of variables declaration//GEN-END:variables
}
