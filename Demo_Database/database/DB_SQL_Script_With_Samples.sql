use demo_db;

CREATE TABLE Suppliers (
    Supplier_ID INT AUTO_INCREMENT PRIMARY KEY,                        
    Supplier_Name VARCHAR(100) NOT NULL,              
    Contact_Name VARCHAR(100),                          
    Contact_Email VARCHAR(100) UNIQUE,                 
    Contact_Phone VARCHAR(20),                         
    Address VARCHAR(255),                               
    City VARCHAR(100),                                
    State VARCHAR(100),                                
    Postal_Code VARCHAR(20),                            
    Country VARCHAR(100),                              
    Business_Type VARCHAR(20)                     
);

INSERT INTO Suppliers (supplier_name, contact_name, contact_email, contact_phone, address, city, state, postal_code, country, business_type)
VALUES 
('Auto Parts Co.', 'John Smith', 'john.smith@autopartsco.com', '555-123-4567', '123 Elm St', 'Springfield', 'IL', '62701', 'USA', 'Manufacturer'),
('Global Distributors Ltd.', 'Sarah Johnson', 'sarah.johnson@globaldist.com', '555-987-6543', '456 Oak St', 'Lincoln', 'NE', '68501', 'USA', 'Distributor'),
('Premium Car Care', 'Michael Lee', 'michael.lee@premiumcarcare.com', '555-222-3333', '789 Pine St', 'Madison', 'WI', '53703', 'USA', 'Retailer'),
('EngineMasters Inc.', 'Linda Green', 'linda.green@enginemasters.com', '555-444-5678', '101 Maple St', 'Columbus', 'OH', '43215', 'USA', 'Service Provider'),
('FastTrack Wholesalers', 'Karen White', 'karen.white@fasttrack.com', '555-555-9999', '202 Birch St', 'Austin', 'TX', '73301', 'USA', 'Wholesaler');
SELECT * FROM Suppliers;



CREATE TABLE Products (
    Product_ID INT AUTO_INCREMENT PRIMARY KEY,                     
    Product_Name VARCHAR(100) NOT NULL,            
    Price DECIMAL(10, 2) NOT NULL CHECK (Price >= 0),                  
    Supplier_ID INT,                               
    Quantity INT NOT NULL CHECK (Quantity >= 0),               
    Category VARCHAR(20),                          
    Description TEXT,                              
    Reorder_Level INT DEFAULT 10,                  
    Reorder_Amount INT DEFAULT 20,                           
    FOREIGN KEY (Supplier_ID) REFERENCES Suppliers(Supplier_ID)
    );
    
select * from products;
    
CREATE TABLE Users (
    User_ID INT AUTO_INCREMENT PRIMARY KEY,                       
    Username VARCHAR(50) UNIQUE NOT NULL,          
    Password VARCHAR(255) NOT NULL,             
    Role ENUM('Admin', 'Manager', 'Staff') DEFAULT 'Staff', 
    Full_Name VARCHAR(100) NOT NULL,                   
    Email VARCHAR(100) UNIQUE NOT NULL,             
    Contact_Number VARCHAR(20),                        
    Address VARCHAR(255)
);

CREATE TABLE Customers (
    Customer_ID INT AUTO_INCREMENT PRIMARY KEY,                           
    Full_Name VARCHAR(100) NOT NULL,                       
    Email VARCHAR(100) UNIQUE NOT NULL,                 
    Contact_Number VARCHAR(20),                             
    Address VARCHAR(255),                                 
    City VARCHAR(100),                                   
    State VARCHAR(100),                                     
    Postal_Code VARCHAR(20),                           
    Country VARCHAR(100),                                  
    Date_Registered VARCHAR(20)                                  
);

INSERT INTO Customers (full_name, email, contact_Number, address, city, state, postal_code, country, date_registered)
VALUES
('John Doe', 'john.doe@example.com', '555-1234', '123 Main St', 'New York', 'NY', '10001', 'USA', '2023-01-15'),
('Jane Smith', 'jane.smith@example.com', '555-5678', '456 Elm St', 'Los Angeles', 'CA', '90001', 'USA', '2023-02-12'),
('Michael Johnson', 'michael.j@example.com', '555-8765', '789 Oak St', 'Chicago', 'IL', '60601', 'USA', '2023-03-10'),
('Emily Davis', 'emily.d@example.com', '555-2345', '101 Pine St', 'Houston', 'TX', '77001', 'USA', '2023-04-20'),
('David Brown', 'david.b@example.com', '555-3456', '202 Cedar St', 'Phoenix', 'AZ', '85001', 'USA', '2023-05-25'),
('Linda Taylor', 'linda.t@example.com', '555-4567', '303 Maple St', 'Philadelphia', 'PA', '19101', 'USA', '2023-06-15'),
('James Miller', 'james.m@example.com', '555-5678', '404 Birch St', 'San Antonio', 'TX', '78201', 'USA', '2023-07-05'),
('Patricia Wilson', 'patricia.w@example.com', '555-6789', '505 Spruce St', 'San Diego', 'CA', '92101', 'USA', '2023-08-20'),
('Robert Moore', 'robert.m@example.com', '555-7890', '606 Fir St', 'Dallas', 'TX', '75201', 'USA', '2023-09-12'),
('Jennifer Clark', 'jennifer.c@example.com', '555-8901', '707 Ash St', 'San Jose', 'CA', '95101', 'USA', '2023-10-01'),
('William Walker', 'william.w@example.com', '555-9012', '808 Cherry St', 'Austin', 'TX', '73301', 'USA', '2023-10-08'),
('Elizabeth Harris', 'elizabeth.h@example.com', '555-0123', '909 Walnut St', 'Jacksonville', 'FL', '32099', 'USA', '2023-10-12'),
('Charles Martin', 'charles.m@example.com', '555-1234', '1010 Chestnut St', 'Fort Worth', 'TX', '76101', 'USA', '2023-10-16'),
('Susan Garcia', 'susan.g@example.com', '555-2345', '1111 Palm St', 'Columbus', 'OH', '43201', 'USA', '2023-10-20');
/*('Joseph Martinez', 'joseph.m@example.com', '555-3456', '1212 Palm St', 'Charlotte', 'NC', '28201', 'USA', '2023-10-25');*/


CREATE TABLE Payments (
    Payment_ID INT AUTO_INCREMENT PRIMARY KEY,                                                                        
    Payment_Method VARCHAR(50),                             
    Payment_Status VARCHAR(20) DEFAULT 'Pending', 
    Payment_Date VARCHAR(20) DEFAULT NULL,       
    Amount DECIMAL(10, 2) NOT NULL    
);

INSERT INTO Payments (payment_method, payment_status, Payment_Date, amount)
VALUES 
('Credit Card', 'Completed', '2024-10-01', 449.97),
('PayPal', 'Completed', '2024-10-02', 274.95),
('Credit Card', 'Pending', '2024-10-03', 199.98),
('Bank Transfer', 'Completed', '2024-10-04', 219.96),
('Credit Card', 'Failed', '2024-10-05', 599.94),
('PayPal', 'Completed', '2024-10-06', 149.97),
('Credit Card', 'Pending', '2024-10-07', 239.96),
('Bank Transfer', 'Completed', '2024-10-08', 199.98),
('Credit Card', 'Completed', '2024-10-09', 199.99);
/*(10, 'PayPal', 'Pending', 464.97, '2024-10-10');*/


CREATE TABLE Orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,                             
    Customer_ID INT,                                       
    Product_ID INT,                                         
    Quantity INT NOT NULL CHECK (Quantity > 0),            
    Total_Cost DECIMAL(10, 2) NOT NULL,                    
    order_status VARCHAR(20) DEFAULT 'Pending',
    order_date VARCHAR(20) DEFAULT NULL,
    Shipped_Date VARCHAR(20) DEFAULT NULL,                               
    Delivery_Date VARCHAR(20) DEFAULT NULL,                             
    Shipping_Address VARCHAR(255),                         
    Payment_ID INT,                                  
    FOREIGN KEY (Customer_ID) REFERENCES Customers(Customer_ID),  
    FOREIGN KEY (Product_ID) REFERENCES Products(Product_ID),    
    FOREIGN KEY (Payment_ID) REFERENCES Payments(Payment_ID) 
);

INSERT INTO Orders (customer_id, product_id, quantity, total_cost, order_status, order_date, Shipped_Date, Delivery_Date, shipping_address, payment_id)
VALUES 
(1, 11, 3, 449.97, 'Shipped', '2024-01-10', '2024-01-12', '2024-01-15', '101 North St, New York, NY', 1),
(2, 10, 5, 274.95, 'Delivered', '2024-01-11', '2024-01-13', '2024-01-17', '202 South St, Los Angeles, CA', 2),
(3, 9, 2, 199.98, 'Pending', '2024-01-12', '2024-01-14', '2024-01-18', '303 West St, Chicago, IL', 3),
(4, 8, 4, 219.96, 'Shipped', '2024-01-13', '2024-01-15', '2024-01-19', '404 East St, Houston, TX', 4),
(5, 7, 6, 599.94, 'Cancelled', '2024-01-14', '2024-01-16', '2024-01-20', '505 North St, Phoenix, AZ', 5),
(6, 6, 3, 149.97, 'Delivered', '2024-01-15', '2024-01-17', '2024-01-21', '606 South St, Philadelphia, PA', 6),
(7, 5, 4, 239.96, 'Pending', '2024-01-16', '2024-01-18', '2024-01-22', '707 West St, San Antonio, TX', 7),
(8, 4, 2, 199.98, 'Shipped', '2024-01-17', '2024-01-19', '2024-01-23', '808 East St, San Diego, CA', 8),
(9, 3, 1, 199.99, 'Delivered', '2024-01-18', '2024-01-20', '2024-01-24', '909 North St, Dallas, TX', 9);
/*(10, 2, 3, 464.97, 'Pending', '2024-01-19', '2024-01-21', '2024-01-25', '1010 South St, San Jose, CA', 10);*/

