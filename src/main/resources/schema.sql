-- Drop tables if they exist to start fresh
DROP TABLE IF EXISTS Vendor_Rating;
DROP TABLE IF EXISTS Payments;
DROP TABLE IF EXISTS Order_Details;
DROP TABLE IF EXISTS Orders;
DROP TABLE IF EXISTS Product;
DROP TABLE IF EXISTS Vendor;
DROP VIEW IF EXISTS VendorSummary;
DROP PROCEDURE IF EXISTS GetVendorOrders;
DROP TRIGGER IF EXISTS calculate_total;

CREATE TABLE Vendor (
    vendor_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    company_name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(15),
    address TEXT,
    gst_number VARCHAR(20)
);

CREATE TABLE Product (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    vendor_id INT,
    product_name VARCHAR(100),
    price DECIMAL(10,2),
    category VARCHAR(50),
    FOREIGN KEY (vendor_id) REFERENCES Vendor(vendor_id) ON DELETE CASCADE
);

CREATE TABLE Orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    vendor_id INT,
    order_date DATE,
    status VARCHAR(20),
    FOREIGN KEY (vendor_id) REFERENCES Vendor(vendor_id) ON DELETE CASCADE
);

CREATE TABLE Order_Details (
    order_detail_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    product_id INT,
    quantity INT,
    total_price DECIMAL(10,2),
    FOREIGN KEY (order_id) REFERENCES Orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES Product(product_id) ON DELETE CASCADE
);

CREATE TABLE Payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    amount DECIMAL(10,2),
    payment_date DATE,
    payment_status VARCHAR(20),
    FOREIGN KEY (order_id) REFERENCES Orders(order_id) ON DELETE CASCADE
);

CREATE TABLE Vendor_Rating (
    rating_id INT PRIMARY KEY AUTO_INCREMENT,
    vendor_id INT,
    rating INT CHECK (rating BETWEEN 1 AND 5),
    feedback TEXT,
    FOREIGN KEY (vendor_id) REFERENCES Vendor(vendor_id) ON DELETE CASCADE
);

-- Advanced Features

DELIMITER //

-- Procedure
CREATE PROCEDURE GetVendorOrders(IN vid INT)
BEGIN
    SELECT * FROM Orders WHERE vendor_id = vid;
END //

-- Trigger
CREATE TRIGGER calculate_total
BEFORE INSERT ON Order_Details
FOR EACH ROW
BEGIN
    SET NEW.total_price = NEW.quantity * 
        (SELECT price FROM Product WHERE product_id = NEW.product_id);
END //

DELIMITER ;

-- View
CREATE VIEW VendorSummary AS
SELECT v.name, COUNT(o.order_id) AS total_orders
FROM Vendor v
LEFT JOIN Orders o ON v.vendor_id = o.vendor_id
GROUP BY v.name;
