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


public class Customers {
    Connection con = DB_Connection.getConnection();
    PreparedStatement ps;
    
    
    // Get table max row
    public int getMax(){
        int id = 0;
        Statement st;
        
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("Select max(Customer_ID) from Customers");
            while(rs.next()){
                id = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id + 1;
    }
    
    
    // Insert data into Products table
    public void insert (int Customer_ID, String Full_Name, String Email, String Contact_Number,
        String Address, String City, String State, String Postal_Code, String Country, String Date_Registered){
        String sql = "insert into Customers values(?,?,?,?,?,?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Customer_ID);
            ps.setString(2, Full_Name);
            ps.setString(3, Email);
            ps.setString(4, Contact_Number);
            ps.setString(5, Address);
            ps.setString(6, City);
            ps.setString(7, State);
            ps.setString(8, Postal_Code);
            ps.setString(9, Country);
            ps.setString(10, Date_Registered);
            
            if (ps.executeUpdate()>0){
              JOptionPane.showMessageDialog(null, "New Customer Added Successfully");
            }
                     
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    // check whenther an email already exists
    public boolean isEmailExist(String Email){
        try{
            ps = con.prepareStatement("Select * from Customers where Email = ?");
            ps.setString(1, Email);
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
    public boolean isPhoneExist(String Contact_Number){
        try{
            ps = con.prepareStatement("Select * from Customers where Contact_Number = ?");
            ps.setString(1, Contact_Number);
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
    public boolean isIDExist(int Customer_ID){
        try{
            ps = con.prepareStatement("Select * from Customers where Customer_ID = ?");
            ps.setInt(1, Customer_ID);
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
    public void getProductValue(JTable Customer_Table, String searchValue){
        String sql = "select * from Customers where concat(Customer_ID,Full_Name,Email,Contact_Number,City,"
                + "State,Postal_Code,Country,Date_Registered)like ? order by Customer_ID desc";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" +searchValue+"%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) Customer_Table.getModel();
            Object[] row;
            while (rs.next()){
                row = new Object[10];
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
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    // Update products values
    public void update(int Customer_ID, String Full_Name, String Email, String Contact_Number,
        String Address, String City, String State, String Postal_Code, String Country, String Date_Registered){
        String sql = "Update Customers set Full_Name=?,Email=?,Contact_Number=?,"
                + "Address=?,City=?,State=?,Postal_Code=?,Country=?,Date_Registered=? Where Customer_ID=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, Full_Name);
            ps.setString(2, Email);
            ps.setString(3, Contact_Number);
            ps.setString(4, Address);
            ps.setString(5, City);
            ps.setString(6, State);
            ps.setString(7, Postal_Code);
            ps.setString(8, Country);
            ps.setString(9, Date_Registered);
            ps.setInt(10, Customer_ID);
            
            if (ps.executeUpdate()>0){
                JOptionPane.showMessageDialog(null, "Customer data updated successfully");
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    // Product data delete
    public void delete(int Customer_ID){
        int yesNo = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this record?", "Customer Delete", JOptionPane.OK_CANCEL_OPTION, 0);
        if (yesNo == JOptionPane.OK_OPTION){
            try {
                ps = con.prepareStatement("Delete from Customers Where Customer_ID=?");
                ps.setInt(1, Customer_ID);
                if (ps.executeUpdate()>0){
                   JOptionPane.showMessageDialog(null, "Customer deleted successfully"); 
                }
            } catch (SQLException ex) {
                Logger.getLogger(Products.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    }
    
}
