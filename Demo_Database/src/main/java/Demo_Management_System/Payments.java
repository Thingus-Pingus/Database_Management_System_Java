package Demo_Management_System;

import DB_Connection.DB_Connection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Payments {
    Connection con = DB_Connection.getConnection();
    PreparedStatement ps;
    
    // Get table max row
    public int getMax(){
        int id = 0;
        Statement st;
        
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("Select max(Payment_ID) from Payments");
            while(rs.next()){
                id = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id + 1;
    }
    
    // Insert data into Products table
    public void insert (int Payment_ID, String Payment_Method, String Payment_Status, String Payment_Date, String Amount){
        String sql = "insert into Payments values(?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Payment_ID);
            ps.setString(2, Payment_Method);
            ps.setString(3, Payment_Status);
            ps.setString(4, Payment_Date);
            ps.setString(5, Amount);
            
            if (ps.executeUpdate()>0){
              JOptionPane.showMessageDialog(null, "New Payment Added Successfully");
            }
                     
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    // check whenther an ID number already exists
    public boolean isIDExist(int Payment_ID){
        try{
            ps = con.prepareStatement("Select * from Payments where Payment_ID = ?");
            ps.setInt(1, Payment_ID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    // Get all the products values from the database products table
    public void getProductValue(JTable Payments_Table, String searchValue){
        String sql = "select * from Payments where concat(Payment_ID,Payment_Method,Payment_Status,Payment_Date)like ? order by Payment_ID desc";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" +searchValue+"%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) Payments_Table.getModel();
            Object[] row;
            while (rs.next()){
                row = new Object[5];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    // Update products values
    public void update(int Payment_ID, String Payment_Method, String Payment_Status, String Payment_Date, String Amount){
        String sql = "Update Payments set Payment_Method=?,Payment_Status=?,Payment_Date=?,Amount=? Where Payment_ID=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, Payment_Method);
            ps.setString(2, Payment_Status);
            ps.setString(3, Payment_Date);
            ps.setString(4, Amount);
            ps.setInt(5, Payment_ID);
            
            if (ps.executeUpdate()>0){
                JOptionPane.showMessageDialog(null, "Payment data updated successfully");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    // Product data delete
    public void delete(int Payment_ID){
        int yesNo = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this record?", "Payments Delete", JOptionPane.OK_CANCEL_OPTION, 0);
        if (yesNo == JOptionPane.OK_OPTION){
            try {
                ps = con.prepareStatement("Delete from Payments Where Payment_ID=?");
                ps.setInt(1, Payment_ID);
                if (ps.executeUpdate()>0){
                   JOptionPane.showMessageDialog(null, "Payment deleted successfully"); 
                }
            } catch (SQLException ex) {
                Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    }
    
}

