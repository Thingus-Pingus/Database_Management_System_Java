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

public class Suppliers {
    Connection con = DB_Connection.getConnection();
    PreparedStatement ps;
    
    
    // Get table max row
    public int getMax(){
        int id = 0;
        Statement st;
        
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("Select max(Supplier_ID) from Suppliers");
            while(rs.next()){
                id = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id + 1;
    }
    
    
    // Insert data into Products table
    public void insert (int Supplier_ID, String Supplier_Name, String Contact_Name, String Contact_Email,
        String Contact_Phone, String Address, String City, String State, String Postal_Code, String Country, String Business_Type){
        String sql = "insert into Suppliers values(?,?,?,?,?,?,?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Supplier_ID);
            ps.setString(2, Supplier_Name);
            ps.setString(3, Contact_Name);
            ps.setString(4, Contact_Email);
            ps.setString(5, Contact_Phone);
            ps.setString(6, Address);
            ps.setString(7, City);
            ps.setString(8, State);
            ps.setString(9, Postal_Code);
            ps.setString(10, Country);
            ps.setString(11, Business_Type);
            
            if (ps.executeUpdate()>0){
              JOptionPane.showMessageDialog(null, "New Supplier Added Successfully");
            }
                     
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    // check whenther an email already exists
    public boolean isEmailExist(String Contact_Email){
        try{
            ps = con.prepareStatement("Select * from Suppliers where Contact_Email = ?");
            ps.setString(1, Contact_Email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    
    // check whenther an phone number already exists
    public boolean isPhoneExist(String Contact_Phone){
        try{
            ps = con.prepareStatement("Select * from Suppliers where Contact_Phone = ?");
            ps.setString(1, Contact_Phone);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    
    // check whenther an ID number already exists
    public boolean isIDExist(int Supplier_ID){
        try{
            ps = con.prepareStatement("Select * from Suppliers where Supplier_ID = ?");
            ps.setInt(1, Supplier_ID);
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
    public void getProductValue(JTable Suppliers_Table, String searchValue){
        String sql = "select * from Suppliers where concat(Supplier_ID,Supplier_Name,Contact_Name,Contact_Phone,City,"
                + "State,Postal_Code,Country,Business_Type)like ? order by Supplier_ID desc";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" +searchValue+"%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) Suppliers_Table.getModel();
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
    
    
    // Update products values
    public void update(int Supplier_ID, String Supplier_Name, String Contact_Name, String Contact_Email,
    String Contact_Phone, String Address, String City, String State, String Postal_Code, String Country, String Business_Type){
        String sql = "Update Suppliers set Supplier_Name=?,Contact_Name=?,Contact_Email=?,Contact_Phone=?,"
                + "Address=?,City=?,State=?,Postal_Code=?,Country=?,Business_Type=? Where Supplier_ID=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, Supplier_Name);
            ps.setString(2, Contact_Name);
            ps.setString(3, Contact_Email);
            ps.setString(4, Contact_Phone);
            ps.setString(5, Address);
            ps.setString(6, City);
            ps.setString(7, State);
            ps.setString(8, Postal_Code);
            ps.setString(9, Country);
            ps.setString(10, Business_Type);
            ps.setInt(11, Supplier_ID);
            
            if (ps.executeUpdate()>0){
                JOptionPane.showMessageDialog(null, "Supplier data updated successfully");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    // Product data delete
    public void delete(int Supplier_ID){
        int yesNo = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this record?", "Supplier Delete", JOptionPane.OK_CANCEL_OPTION, 0);
        if (yesNo == JOptionPane.OK_OPTION){
            try {
                ps = con.prepareStatement("Delete from Suppliers Where Supplier_ID=?");
                ps.setInt(1, Supplier_ID);
                if (ps.executeUpdate()>0){
                   JOptionPane.showMessageDialog(null, "Supplier deleted successfully"); 
                }
            } catch (SQLException ex) {
                Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    }
    
}
