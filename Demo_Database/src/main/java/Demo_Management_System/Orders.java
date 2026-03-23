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

public class Orders {
    Connection con = DB_Connection.getConnection();
    PreparedStatement ps;
    
    
    // Get table max row
    public int getMax(){
        int id = 0;
        Statement st;
        
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("Select max(Order_ID) from Orders");
            while(rs.next()){
                id = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id + 1;
    }
    
    
    // Insert data into Products table
    public void insert (int Order_ID, String Customer_ID, String Product_ID, String Quantity, String Total_Cost, String Order_Status, 
        String Order_Date, String Shipped_Date, String Delivery_Date, String Shipping_Address, String Payment_ID){
        String sql = "insert into Orders values(?,?,?,?,?,?,?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Order_ID);
            ps.setString(2, Customer_ID);
            ps.setString(3, Product_ID);
            ps.setString(4, Quantity);
            ps.setString(5, Total_Cost);
            ps.setString(6, Order_Status);
            ps.setString(7, Order_Date);
            ps.setString(8, Shipped_Date);
            ps.setString(9, Delivery_Date);
            ps.setString(10, Shipping_Address);
            ps.setString(11, Payment_ID);
            
            if (ps.executeUpdate()>0){
              JOptionPane.showMessageDialog(null, "New Order Added Successfully");
            }
                     
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
       
    // check whenther an ID number already exists
    public boolean isIDExist(int Order_ID){
        try{
            ps = con.prepareStatement("Select * from Orders where Order_ID = ?");
            ps.setInt(1, Order_ID);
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
    public void getProductValue(JTable Orders_Table, String searchValue){
        String sql = "select * from Orders where concat(Order_ID,Customer_ID,Product_ID,Order_Status,Order_Date,"
                + "Shipped_Date,Delivery_Date,Payment_ID)like ? order by Order_ID desc";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" +searchValue+"%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) Orders_Table.getModel();
            Object[] row;
            while (rs.next()){
                row = new Object[11];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                row[6] = rs.getString(7);
                row[7] = rs.getString(8);
                row[8] = rs.getString(9);
                row[9] = rs.getString(10);
                row[10] = rs.getString(11);
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    // Update orders values
    public void update(int Order_ID, String Customer_ID, String Product_ID, String Quantity, String Total_Cost, String Order_Status, 
        String Order_Date, String Shipped_Date, String Delivery_Date, String Shipping_Address, String Payment_ID){
        String sql = "Update Orders set Customer_ID=?,Product_ID=?,Quantity=?,Total_Cost=?,"
                + "Order_Status=?,Order_Date=?,Shipped_Date=?,Delivery_Date=?,Shipping_Address=?,Payment_ID=? Where Order_ID=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, Customer_ID);
            ps.setString(2, Product_ID);
            ps.setString(3, Quantity);
            ps.setString(4, Total_Cost);
            ps.setString(5, Order_Status);
            ps.setString(6, Order_Date);
            ps.setString(7, Shipped_Date);
            ps.setString(8, Delivery_Date);
            ps.setString(9, Shipping_Address);
            ps.setString(10, Payment_ID);
            ps.setInt(11, Order_ID);
            
            if (ps.executeUpdate()>0){
                JOptionPane.showMessageDialog(null, "Order data updated successfully");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    // Product data delete
    public void delete(int Order_ID){
        int yesNo = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this record?", "Order Delete", JOptionPane.OK_CANCEL_OPTION, 0);
        if (yesNo == JOptionPane.OK_OPTION){
            try {
                ps = con.prepareStatement("Delete from Orders Where Order_ID=?");
                ps.setInt(1, Order_ID);
                if (ps.executeUpdate()>0){
                   JOptionPane.showMessageDialog(null, "Order deleted successfully"); 
                }
            } catch (SQLException ex) {
                Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    }
    
}
