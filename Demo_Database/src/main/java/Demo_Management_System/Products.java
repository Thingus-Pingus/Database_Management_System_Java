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

public class Products {
    Connection con = DB_Connection.getConnection();
    PreparedStatement ps;
    
    // Get table max row
    public int getMax(){
        int id = 0;
        Statement st;
        
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("Select max(product_id) from products");
            while(rs.next()){
                id = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id + 1;
    }
    
    // Insert data into Products table
    public void insert (int Product_ID, String Product_Name, String Price, String Supplier_ID,
    String Quantity, String Category, String Description, String Reorder_Level, String Reorder_Amount){
        String sql = "insert into products values(?,?,?,?,?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Product_ID);
            ps.setString(2, Product_Name);
            ps.setString(3, Price);
            ps.setString(4, Supplier_ID);
            ps.setString(5, Quantity);
            ps.setString(6, Category);
            ps.setString(7, Description);
            ps.setString(8, Reorder_Level);
            ps.setString(9, Reorder_Amount);
            
            if (ps.executeUpdate()>0){
              JOptionPane.showMessageDialog(null, "New Product Added Successfully");
            }
                     
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    // check whenther an ID number already exists
    public boolean isIDExist(int Product_ID){
        try{
            ps = con.prepareStatement("Select * from Products where Product_ID = ?");
            ps.setInt(1, Product_ID);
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
    public void getProductValue(JTable Product_Table, String searchValue){
        String sql = "select * from Products where concat(Product_ID,Product_Name,Supplier_ID,Category,Description)like ? order by Product_ID desc";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" +searchValue+"%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) Product_Table.getModel();
            Object[] row;
            while (rs.next()){
                row = new Object[9];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                row[6] = rs.getString(7);
                row[7] = rs.getString(8);
                row[8] = rs.getString(9);
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    // Update products values
    public void update(int Product_ID, String Product_Name, String Price, String Supplier_ID,
    String Quantity, String Category, String Description, String Reorder_Level, String Reorder_Amount){
        String sql = "Update Products set Product_Name=?,Price=?,Supplier_ID=?,Quantity=?,Category=?,"
                + "Description=?,Reorder_Level=?,Reorder_Amount=? Where Product_ID=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, Product_Name);
            ps.setString(2, Price);
            ps.setString(3, Supplier_ID);
            ps.setString(4, Quantity);
            ps.setString(5, Category);
            ps.setString(6, Description);
            ps.setString(7, Reorder_Level);
            ps.setString(8, Reorder_Amount);
            ps.setInt(9, Product_ID);
            
            if (ps.executeUpdate()>0){
                JOptionPane.showMessageDialog(null, "Product data updated successfully");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    // Product data delete
    public void delete(int Product_ID){
        int yesNo = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this record?", "Product Delete", JOptionPane.OK_CANCEL_OPTION, 0);
        if (yesNo == JOptionPane.OK_OPTION){
            try {
                ps = con.prepareStatement("Delete from Products Where Product_ID=?");
                ps.setInt(1, Product_ID);
                if (ps.executeUpdate()>0){
                   JOptionPane.showMessageDialog(null, "Product deleted successfully"); 
                }
            } catch (SQLException ex) {
                Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    }
    
}
