
package pharmacy.management.system.login;

import code.DBpharmacy;
import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import net.proteanit.sql.DbUtils;

public final class billingprocess extends javax.swing.JFrame {

    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs= null;
    DefaultTableModel df;
 
    public billingprocess() {
        initComponents();
        conn = DBpharmacy.connect();
       tableload();
       //Table6load();
    }
    // Load data into Table5 from updatepage table
    public void tableload(){
        try {
            String sql="SELECT * from updatepage";
                    pst=conn.prepareStatement(sql);
                    rs=pst.executeQuery();
                    Table5.setModel(DbUtils.resultSetToTableModel(rs));
                 
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,e);
        }    
    }
        
    // Load data into Table6 from billingprocess table
 public void billing()
 {
 double total = Double.parseDouble(totalcost.getText());
double pay = Double.parseDouble(payement.getText());
double bal = Double.parseDouble(balance.getText());
   
   
   int lastid =0;
  
  
        try {
            String query="insert into billing(totalamount,payement,balance)values(?,?,?)";
            pst = conn.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
            pst.setDouble(1, total);
            pst.setDouble(2, pay);
            pst.setDouble(3, bal);
            pst.executeUpdate();
            rs = pst.getGeneratedKeys();
            
            if(rs.next())
            {
                lastid = rs.getInt(1);
                
            }
            
            
          int rows = Table6.getRowCount();  
          String query1 ="insert into invoice(medicineid,mediname,price,quantity,totalamount,date)values(?,?,?,?,?,?)";
          PreparedStatement pst1 = conn.prepareStatement(query1);
            
            
            int medicineid;
            String mediname="";
            Double price;
            int quantity;
            String date="";
            double totalcost=0;
             
              
              for(int i=0; i<Table6.getRowCount();i++)
              {
              medicineid=   Integer.parseInt(Table6.getValueAt(i, 0).toString().trim());  
              mediname=(String)Table6.getValueAt(i,1);
              price = Double.parseDouble(Table6.getValueAt(i, 2).toString().trim());
              quantity   = Integer.parseInt(Table6.getValueAt(i, 3).toString().trim());
              totalcost=Double.parseDouble(Table6.getValueAt(i, 4).toString().trim());
              date = Table6.getValueAt(i, 5).toString();
              
               pst1.setInt(1,medicineid);
               pst1.setString(2,mediname);
               pst1.setDouble(3,price);
               pst1.setInt(4,quantity);
               pst1.setDouble(5,totalcost);
               pst1.setString(6, date);
               pst1.executeUpdate();
              }
              
              
              JOptionPane.showMessageDialog(this,"Sales Completed");
                  
        
        } catch (SQLException ex) {
            Logger.getLogger(billingprocess.class.getName()).log(Level.SEVERE, null, ex);
        }
 }
 public void bill()
 {
     String total =totalcost.getText();
     String pay =payement.getText();
     String bal =balance.getText();
     
     DefaultTableModel model=new DefaultTableModel();
     model = (DefaultTableModel)Table6.getModel();
     txtbill.setText(txtbill.getText()+ "******************************************\n");
     txtbill.setText(txtbill.getText()+ "        Pharmacy Management System     \n");
     txtbill.setText(txtbill.getText()+ "******************************************\n");
     //Heading
     txtbill.setText(txtbill.getText()+ "Poduct" + "\t" + "Price" +"\t"+ "Amount" + "\n" );
     
     
     for (int i =0; i<model.getRowCount();i++)
     {
      String pname = model.getValueAt(i, 1).toString();
      String price = model.getValueAt(i, 2).toString();
      String amount = model.getValueAt(i, 4).toString();
 
      
      txtbill.setText(txtbill.getText()+ pname + "\t" + price +"\t"+ amount + "\n" );
     }
      txtbill.setText(txtbill.getText()+ "\n");
     
      txtbill.setText(txtbill.getText()+ "\t"+"\t" +"total   :"+ total +"\n");
      txtbill.setText(txtbill.getText()+ "\t"+"\t" +"payement:"+ pay+"\n");
      txtbill.setText(txtbill.getText()+ "\t"+"\t" +"balance :"+ bal +"\n");
      txtbill.setText(txtbill.getText()+ "\n");
      txtbill.setText(txtbill.getText()+ "******************************************\n");
      txtbill.setText(txtbill.getText()+ "          THANK YOU COME AGAIN     \n");
     //Heading
         }
          
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Searchbox = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        idbox = new javax.swing.JTextField();
        namebox = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        pricebox = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        quantitybox = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        datebox = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        payement = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        totalcost = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        balance = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table5 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        Table6 = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtbill = new javax.swing.JTextArea();
        printbil = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 0, 0));
        jLabel1.setText("Check Avalibility");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel2.setText("Name of the medicine");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel3.setText("Search");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 110, -1, -1));

        Searchbox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        Searchbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchboxActionPerformed(evt);
            }
        });
        Searchbox.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SearchboxKeyReleased(evt);
            }
        });
        getContentPane().add(Searchbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 110, 190, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 0, 0));
        jLabel4.setText("Billing");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel5.setText("Medicine ID");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, -1, -1));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel6.setText("Name of medicine");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, -1, -1));

        idbox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        idbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idboxActionPerformed(evt);
            }
        });
        getContentPane().add(idbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 230, 170, -1));

        namebox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        namebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameboxActionPerformed(evt);
            }
        });
        getContentPane().add(namebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 280, 160, -1));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel7.setText("Price Rs.");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 340, -1, -1));

        pricebox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        pricebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                priceboxActionPerformed(evt);
            }
        });
        getContentPane().add(pricebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 340, 170, -1));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel8.setText("Qty of Medicine");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, -1, -1));

        quantitybox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        quantitybox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quantityboxActionPerformed(evt);
            }
        });
        getContentPane().add(quantitybox, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 440, 50, -1));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel9.setText("Date");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 500, -1, -1));

        datebox.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        datebox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateboxActionPerformed(evt);
            }
        });
        getContentPane().add(datebox, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 500, 180, 40));

        jButton1.setBackground(new java.awt.Color(102, 255, 102));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton1.setText("Add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 600, -1, -1));

        jButton2.setBackground(new java.awt.Color(102, 255, 102));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton2.setText("Clear Data");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 600, 150, -1));

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel10.setText("Total cost Rs.");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 80, -1, -1));

        payement.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        getContentPane().add(payement, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 140, 140, 40));

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel11.setText("Payement Rs.");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 140, -1, -1));

        totalcost.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        getContentPane().add(totalcost, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 80, 140, 40));

        jLabel12.setFont(new java.awt.Font("Times New Roman", 1, 34)); // NOI18N
        jLabel12.setText("Balance Rs.");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 200, -1, -1));

        balance.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        getContentPane().add(balance, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 200, 140, -1));

        Table5.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        Table5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Medicine ID", "Medicine Name", "Medi. Quantity", "manuf. Date", "Expire Date", "Price"
            }
        ));
        Table5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table5MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Table5);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 70, 540, 190));

        Table6.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        Table6.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "medicineid", "mediname", "price", "quantity", "totalamount", "date"
            }
        ));
        Table6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table6MouseClicked(evt);
            }
        });
        Table6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Table6KeyPressed(evt);
            }
        });
        jScrollPane2.setViewportView(Table6);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 320, 560, 250));

        jButton4.setBackground(new java.awt.Color(102, 255, 102));
        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton4.setText("Back");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 620, 100, 40));

        jButton5.setBackground(new java.awt.Color(102, 255, 102));
        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton5.setText("Cancel");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 620, 110, 40));

        jButton3.setBackground(new java.awt.Color(102, 255, 102));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jButton3.setText("Bill Calculate");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 250, -1, -1));

        txtbill.setColumns(20);
        txtbill.setFont(new java.awt.Font("Monospaced", 0, 14)); // NOI18N
        txtbill.setRows(5);
        jScrollPane3.setViewportView(txtbill);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 300, 340, 260));

        printbil.setBackground(new java.awt.Color(102, 255, 102));
        printbil.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        printbil.setText("Print");
        printbil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printbilActionPerformed(evt);
            }
        });
        getContentPane().add(printbil, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 570, -1, 40));
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(1150, 30, 100, 30));

        jLabel14.setBackground(new java.awt.Color(102, 255, 102));
        jLabel14.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/billing.jpg"))); // NOI18N
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(-60, -10, 1640, 700));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void nameboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameboxActionPerformed

    private void idboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idboxActionPerformed

    private void SearchboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SearchboxActionPerformed

    private void quantityboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quantityboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_quantityboxActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        Cashier1page lpage =new Cashier1page();
        lpage.setVisible(true);
        dispose();     // Close the billing process window
    
    }//GEN-LAST:event_jButton4ActionPerformed

    private void SearchboxKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SearchboxKeyReleased
        // search data code
      String searchText = Searchbox.getText().toLowerCase();
        DefaultTableModel model = (DefaultTableModel) Table5.getModel();
        TableRowSorter<DefaultTableModel> tr = new TableRowSorter<>(model);
        Table5.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter("(?i)" + searchText));
    }//GEN-LAST:event_SearchboxKeyReleased

    private void Table5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table5MouseClicked
       //selected data add the table(select karapu data table eken penwana akaraya)
        int selectedIndex = Table5.getSelectedRow();
        if (selectedIndex != -1) {
            idbox.setText(Table5.getValueAt(selectedIndex, 0).toString());
            namebox.setText(Table5.getValueAt(selectedIndex, 1).toString());
            pricebox.setText(Table5.getValueAt(selectedIndex, 5).toString()); // Check this index matches your price column
        }
    
    }//GEN-LAST:event_Table5MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
        double price = Double.parseDouble(pricebox.getText().trim());
         int qty    = Integer.parseInt(quantitybox.getText().trim());
         String date = datebox.getText().trim();
           double total = price * qty;
   
   
   
        df=(DefaultTableModel)Table6.getModel();
        df.addRow(new Object[]
        { 
            
           idbox.getText(),
           namebox.getText(),      // 0 mediname
           price,                  // 1 price
           qty,                    // 2 quantit               // 3 date
           total,
           date     
        
    });
 
 
        
        double sum =0;
        for(int i=0; i<Table6.getRowCount();i++)
        {
          sum += Double.parseDouble(Table6.getValueAt(i, 4).toString());
        }                

         totalcost.setText(String.valueOf(sum));
         idbox.setText("");
            namebox.setText("");
            pricebox.setText("");
            quantitybox.setText("");
            datebox.setText("");
            
    }//GEN-LAST:event_jButton1ActionPerformed

    private void priceboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_priceboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_priceboxActionPerformed

    private void dateboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateboxActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
 // Clear input fields
        idbox.setText("");
        namebox.setText("");
        pricebox.setText("");
        quantitybox.setText("");
        datebox.setText("");
        payement.setText("");
        totalcost.setText("");
        balance.setText("");
        txtbill.setText("");
           DefaultTableModel model = (DefaultTableModel) Table6.getModel();
    model.setRowCount(0);
 
   
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
    DefaultTableModel model = (DefaultTableModel) Table6.getModel();
    model.setRowCount(0);
    
    }//GEN-LAST:event_jButton5ActionPerformed

    private void Table6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_Table6MouseClicked

    private void Table6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Table6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Table6KeyPressed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
      double pay = Double.parseDouble(payement.getText());
        double totalamount = Double.parseDouble(totalcost.getText());
        double bal = pay - totalamount;      
      balance.setText(String.valueOf(bal));
      
      billing();
      bill();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void printbilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printbilActionPerformed
        // TODO add your handling code here:
        try{
        txtbill.print();
    
    } catch (PrinterException ex) {
    
        Logger.getLogger(billingprocess.class.getName()).log(Level.SEVERE, null, ex);
    
   
    }//GEN-LAST:event_printbilActionPerformed
    }
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> new billingprocess().setVisible(true));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Searchbox;
    private javax.swing.JTable Table5;
    private javax.swing.JTable Table6;
    private javax.swing.JTextField balance;
    private javax.swing.JTextField datebox;
    private javax.swing.JTextField idbox;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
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
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField namebox;
    private javax.swing.JTextField payement;
    private javax.swing.JTextField pricebox;
    private javax.swing.JButton printbil;
    private javax.swing.JTextField quantitybox;
    private javax.swing.JTextField totalcost;
    private javax.swing.JTextArea txtbill;
    // End of variables declaration//GEN-END:variables

 

}
