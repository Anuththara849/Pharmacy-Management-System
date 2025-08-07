
package pharmacy.management.system.login;

import code.DBpharmacy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import net.proteanit.sql.DbUtils;


public class ExpireditemReport extends javax.swing.JFrame {

    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs= null;
    
    public ExpireditemReport() {
        initComponents();
         conn = DBpharmacy.connect();
       tableload();
       loadExpiredItems();  
     }
    private void tableload(){
        try {
            String sql=("SELECT * from updatepage");
                    pst=conn.prepareStatement(sql);
                    rs=pst.executeQuery(sql);
                    Table3.setModel(DbUtils.resultSetToTableModel(rs));
                 
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading updatepage table: " + e.getMessage());
        }   
    }
     private void loadExpiredItems() {
        try {
            String sql = "SELECT * FROM expireditem";
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();
            Table4.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading expired items: " + e.getMessage());
        }
    }
    

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        Table4 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        Table3 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        exdatebox = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        idbox = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        namebox = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        manufdatebox = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        quantitybox = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Table4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        Table4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "medicineid", "medicinename", "mediquantity", "expiredate"
            }
        ));
        Table4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table4MouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Table4MouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(Table4);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 450, 640, 220));

        Table3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        Table3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "medicineid", "medicinename", "medicinequality", "manufdate", "expiredate", "price"
            }
        ));
        Table3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table3MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(Table3);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 640, 330));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 0, 0));
        jLabel1.setText("Expired item Report");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 10, 370, 40));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 255));
        jLabel2.setText("Show the Report");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 60, -1, 40));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel3.setText("Enter Date:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 110, 210, 30));

        exdatebox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        exdatebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exdateboxActionPerformed(evt);
            }
        });
        exdatebox.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                exdateboxKeyReleased(evt);
            }
        });
        getContentPane().add(exdatebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 110, 190, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 255));
        jLabel4.setText("Expire Medicine Details");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 160, -1, -1));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel5.setText("Medicine ID:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 210, 230, -1));

        idbox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        idbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idboxActionPerformed(evt);
            }
        });
        getContentPane().add(idbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 210, 190, -1));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel6.setText("Medicine Name:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 270, 250, -1));

        namebox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        namebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameboxActionPerformed(evt);
            }
        });
        getContentPane().add(namebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 270, 190, -1));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel7.setText("Quantity:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 330, -1, -1));

        jButton1.setBackground(new java.awt.Color(102, 255, 102));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton1.setText("Exp - Report");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 490, -1, -1));

        jButton2.setBackground(new java.awt.Color(102, 255, 102));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton2.setText("Delete");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 550, -1, -1));

        jButton3.setBackground(new java.awt.Color(102, 255, 102));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton3.setText("Back");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 600, -1, -1));

        jButton4.setBackground(new java.awt.Color(102, 255, 102));
        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton4.setText("Cancel");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 600, -1, -1));

        manufdatebox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        manufdatebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manufdateboxActionPerformed(evt);
            }
        });
        getContentPane().add(manufdatebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 400, 190, 40));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel9.setText("Manuf-Date:");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 400, -1, -1));

        quantitybox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        quantitybox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quantityboxActionPerformed(evt);
            }
        });
        getContentPane().add(quantitybox, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 335, 190, -1));

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/11.jpg"))); // NOI18N
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, -20, 1370, 840));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void exdateboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exdateboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_exdateboxActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
      DefaultTableModel tblModel = (DefaultTableModel) Table3.getModel();
    int selectedIndex = Table3.getSelectedRow();

    if (selectedIndex != -1) {
        // Assuming column 0 contains the medicine ID
        String medicineId = Table3.getValueAt(selectedIndex, 0).toString();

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
        exdatebox.setText("");
        manufdatebox.setText("");
        
    } else {
        if (Table3.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Table is Empty.");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a single row to delete.");
        }
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
           Managerpage mpage=new Managerpage();
        mpage.setVisible(true);
        dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void nameboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameboxActionPerformed

    private void manufdateboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manufdateboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_manufdateboxActionPerformed

    private void quantityboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quantityboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_quantityboxActionPerformed

    private void Table3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table3MouseClicked
    int selectedIndex = Table3.getSelectedRow();
    if (selectedIndex != -1) {
       
        idbox.setText(Table3.getValueAt(selectedIndex, 0).toString());
        namebox.setText(Table3.getValueAt(selectedIndex, 1).toString());
        quantitybox.setText(Table3.getValueAt(selectedIndex, 2).toString());
        manufdatebox.setText(Table3.getValueAt(selectedIndex, 3).toString());
        exdatebox.setText(Table3.getValueAt(selectedIndex,4).toString());
       
    } 
    }//GEN-LAST:event_Table3MouseClicked

    private void idboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idboxActionPerformed

    private void exdateboxKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_exdateboxKeyReleased
         String searchText = exdatebox.getText().toLowerCase();
        DefaultTableModel model = (DefaultTableModel) Table3.getModel();
        TableRowSorter<DefaultTableModel> tr = new TableRowSorter<>(model);
        Table3.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter("(?i)" + searchText));
    }//GEN-LAST:event_exdateboxKeyReleased

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    
       int medicineid = Integer.parseInt(idbox.getText());
       String medicinename= namebox.getText();
       int mediquantity = Integer.parseInt(quantitybox.getText());
       String expiredate= exdatebox.getText();
      
       
        try {
            String sql="INSERT INTO expireditem(medicineid,medicinename,mediquantity,expiredate)VALUES( '"+medicineid+"','"+medicinename+"','"+mediquantity+"','"+expiredate+"')";
        pst=conn.prepareStatement(sql);
        pst.execute();
        JOptionPane.showMessageDialog(null,"Your data is submitted");
        
        idbox.setText("");
        namebox.setText("");
        quantitybox.setText("");
        exdatebox.setText("");
        
        tableload();
            loadExpiredItems();
      
        
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
                                          

    }//GEN-LAST:event_jButton1ActionPerformed

    private void Table4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_Table4MouseClicked

    private void Table4MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table4MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_Table4MouseReleased

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
       System.exit(0);
    }//GEN-LAST:event_jButton4ActionPerformed

    
    public static void main(String args[]) {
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
            java.util.logging.Logger.getLogger(ExpireditemReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ExpireditemReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ExpireditemReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ExpireditemReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */  /* Set the Nimbus look and feel */
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ExpireditemReport().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Table3;
    private javax.swing.JTable Table4;
    private javax.swing.JTextField exdatebox;
    private javax.swing.JTextField idbox;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField manufdatebox;
    private javax.swing.JTextField namebox;
    private javax.swing.JTextField quantitybox;
    // End of variables declaration//GEN-END:variables
}