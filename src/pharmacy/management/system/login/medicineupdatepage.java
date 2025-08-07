
package pharmacy.management.system.login;

import code.DBpharmacy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import net.proteanit.sql.DbUtils;

public class medicineupdatepage extends javax.swing.JFrame {
//table data preview karana code eka 
    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs= null;
 
    public medicineupdatepage() {
        initComponents();
        conn = DBpharmacy.connect();
       tableload();
     }
    public void tableload(){
        try {
            String sql=("SELECT * from updatepage");
                    pst=conn.prepareStatement(sql);
                    rs=pst.executeQuery(sql);
                    table1.setModel(DbUtils.resultSetToTableModel(rs));
                 
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e);
        }    

    }
       private boolean isValidDate(String dateStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            sdf.parse(dateStr);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    // Validate input fields before DB operations
    private boolean validateInputs() {
        String medicinename = namebox.getText().trim();
        String quantityStr = quantitybox.getText().trim();
        String manufdate = datebox.getText().trim();
        String expiredate = exdatebox.getText().trim();
        String priceStr = pricebox.getText().trim();

        if (medicinename.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Medicine name cannot be empty.");
            return false;
        }
        if (quantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Quantity cannot be empty.");
            return false;
        }
        try {
            int quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Quantity must be a positive integer.");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantity must be a valid integer.");
            return false;
        }
        if (!isValidDate(manufdate)) {
            JOptionPane.showMessageDialog(this, "Manufacture date must be a valid date in yyyy-MM-dd format.");
            return false;
        }
        if (!isValidDate(expiredate)) {
            JOptionPane.showMessageDialog(this, "Expiry date must be a valid date in yyyy-MM-dd format.");
            return false;
        }
        if (priceStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Price cannot be empty.");
            return false;
        }
        try {
             double price = Double.parseDouble(priceStr);
            if (price < 0) {
                JOptionPane.showMessageDialog(this, "Price cannot be negative.");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be a valid integer.");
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
        jTextField1 = new javax.swing.JTextField();
        idbox = new javax.swing.JTextField();
        namebox = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        pricebox = new javax.swing.JTextField();
        exdatebox = new javax.swing.JTextField();
        quantitybox = new javax.swing.JTextField();
        datebox = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table1 = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1366, 768));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel1.setText("Search");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, -1, -1));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel2.setText("Medicine ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 160, -1, 30));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel3.setText("Medicine name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 230, -1, -1));

        jTextField1.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });
        getContentPane().add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, 260, -1));

        idbox.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        idbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idboxActionPerformed(evt);
            }
        });
        getContentPane().add(idbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 160, 260, -1));

        namebox.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        namebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameboxActionPerformed(evt);
            }
        });
        getContentPane().add(namebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, 260, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 40)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 204, 0));
        jLabel4.setText("Medicine Update Page");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 10, -1, 50));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel5.setText("Medicine quantity");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 90, -1, -1));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel6.setText("Manufacture date");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 150, -1, -1));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel7.setText("Expire date");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 210, -1, -1));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel8.setText("Price Rs.");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 270, -1, -1));

        pricebox.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        getContentPane().add(pricebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 280, 250, -1));

        exdatebox.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        exdatebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exdateboxActionPerformed(evt);
            }
        });
        getContentPane().add(exdatebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 220, 250, -1));

        quantitybox.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        quantitybox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quantityboxActionPerformed(evt);
            }
        });
        getContentPane().add(quantitybox, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 100, 250, -1));

        datebox.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        datebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateboxActionPerformed(evt);
            }
        });
        getContentPane().add(datebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 160, 250, -1));

        jButton1.setBackground(new java.awt.Color(102, 255, 102));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton1.setText("Insert");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 350, 160, -1));

        jButton2.setBackground(new java.awt.Color(102, 255, 102));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 410, 160, -1));

        jButton3.setBackground(new java.awt.Color(102, 255, 102));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 470, 160, -1));

        jButton4.setBackground(new java.awt.Color(102, 255, 102));
        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton4.setText("Clear data");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 530, 160, -1));

        table1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "medicineid", "medicinename", "mediquantity", "manufdate", "expiredate", "price"
            }
        ));
        table1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                table1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 350, 790, 300));

        jButton5.setBackground(new java.awt.Color(102, 255, 102));
        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton5.setText("Back");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 600, -1, -1));

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 40)); // NOI18N
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/update1.jpg"))); // NOI18N
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(-480, -30, 1870, 800));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void nameboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameboxActionPerformed

    private void dateboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateboxActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void quantityboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quantityboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_quantityboxActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   int selectedIndex = table1.getSelectedRow();

if (selectedIndex != -1) {
    
    
    String medicinename = namebox.getText();
    int mediquantity = Integer.parseInt(quantitybox.getText());
    String manufdate = datebox.getText();
    String expiredate = exdatebox.getText();
    double price = Double.parseDouble(pricebox.getText());

    // Update table row values
    
    table1.setValueAt(medicinename, selectedIndex, 1); // Assuming column 1 is name
    table1.setValueAt(mediquantity, selectedIndex, 2); // Column 2: quantity
    table1.setValueAt(manufdate, selectedIndex, 3);    // Column 3: manufacture date
    table1.setValueAt(expiredate, selectedIndex, 4);   // Column 4: expiry date
    table1.setValueAt(price, selectedIndex, 5);        // Column 5: price
    
    JOptionPane.showMessageDialog(this,"Update Successfully..");
        idbox.setText("");
        namebox.setText("");
        quantitybox.setText("");
        datebox.setText("");
        exdatebox.setText("");
        pricebox.setText("");
}  else{
        if(selectedIndex != -1) {
            JOptionPane.showMessageDialog(this, "Table is Empty..");
        }else{
            JOptionPane.showMessageDialog(this,"Please select single Row For Update..");
        }
        } 
 
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
    DefaultTableModel tblModel = (DefaultTableModel) table1.getModel();
    int selectedIndex = table1.getSelectedRow();

    if (selectedIndex != -1) {
        // Assuming column 0 contains the medicine ID
        String medicineId = table1.getValueAt(selectedIndex, 0).toString();

        try {
            String sql = "DELETE FROM updatepage WHERE medicineid = ?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, medicineId);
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
        idbox.setText("");
        namebox.setText("");
        quantitybox.setText("");
        datebox.setText("");
        exdatebox.setText("");
        pricebox.setText("");
    } else {
        if (table1.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Table is Empty.");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a single row to delete.");
        }}
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
      if (!validateInputs()) return; 
        String medicinename= namebox.getText();
       int mediquantity = Integer.parseInt(quantitybox.getText());
       String manufdate= datebox.getText();
       String expiredate= exdatebox.getText();
       double price        = Double.parseDouble(pricebox.getText());
       
      
       
        try {
            String sql="INSERT INTO updatepage(medicinename,mediquantity,manufdate,expiredate,price)VALUES( '"+medicinename+"','"+mediquantity+"','"+manufdate+"','"+expiredate+"','"+price+"')";
        pst=conn.prepareStatement(sql);
        pst.execute();
        JOptionPane.showMessageDialog(null,"Your data is submitted");
        
        idbox.setText("");
        namebox.setText("");
        quantitybox.setText("");
        datebox.setText("");
        exdatebox.setText("");
        pricebox.setText("");
        
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        
       tableload();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void idboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idboxActionPerformed
        
    }//GEN-LAST:event_idboxActionPerformed

    private void table1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table1MouseClicked
        
        int selectedIndex = table1.getSelectedRow();
    
    if (selectedIndex != -1) {
        idbox.setText(table1.getValueAt(selectedIndex, 0).toString());
        namebox.setText(table1.getValueAt(selectedIndex, 1).toString());
        quantitybox.setText(table1.getValueAt(selectedIndex, 2).toString());
        datebox.setText(table1.getValueAt(selectedIndex, 3).toString());
        exdatebox.setText(table1.getValueAt(selectedIndex, 4).toString());
        pricebox.setText(table1.getValueAt(selectedIndex, 5).toString());
    }     
    }//GEN-LAST:event_table1MouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        Managerpage mpage=new Managerpage();
        mpage.setVisible(true);
        dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        jTextField1.setText("");
        idbox.setText("");
        namebox.setText("");
        quantitybox.setText("");
        datebox.setText("");
        exdatebox.setText("");
        pricebox.setText("");      
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        String searchText = jTextField1.getText().toLowerCase();
        DefaultTableModel model = (DefaultTableModel) table1.getModel();
        TableRowSorter<DefaultTableModel> tr = new TableRowSorter<>(model);
        table1.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter("(?i)" + searchText)); // Case-insensitive search
    
    }//GEN-LAST:event_jTextField1KeyReleased

    private void exdateboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exdateboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_exdateboxActionPerformed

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
            java.util.logging.Logger.getLogger(medicineupdatepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(medicineupdatepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(medicineupdatepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(medicineupdatepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new medicineupdatepage().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField datebox;
    private javax.swing.JTextField exdatebox;
    private javax.swing.JTextField idbox;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField namebox;
    private javax.swing.JTextField pricebox;
    private javax.swing.JTextField quantitybox;
    private javax.swing.JTable table1;
    // End of variables declaration//GEN-END:variables
}
