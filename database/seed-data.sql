USE inventory_db;
-- ==========================================
-- 1. PARENT TABLES (No Foreign Keys)
-- ==========================================

-- Suppliers (Matches Supplier.java -> @Table(name = "supplier"))
INSERT IGNORE INTO suppliers (id, name, address, contact_person, contact_number, email) VALUES
                                                                                           (1, 'Apex Semiconductor & Tech', 'Plot 42, MIDC Electronic Zone, Navi Mumbai, Maharashtra', 'Rohan Deshmukh', '+91-9820112233', 'rohan.d@apextech.in'),
                                                                                           (2, 'VoltCore Components Ltd', '148 Lamington Road, Grant Road East, Mumbai, Maharashtra', 'Priya Nair', '+91-9833445566', 'orders@voltcore.co.in'),
                                                                                           (3, 'Nexus Peripherals & Computing', 'Unit 12, Hinjawadi IT Park Phase 2, Pune, Maharashtra', 'Vikram Kulkarni', '+91-9765009988', 'vikram@nexusperipherals.com'),
                                                                                           (4, 'CircuitWave Embedded Systems', '89 SP Road, Thigalarapete, Bengaluru, Karnataka', 'Ananya Iyer', '+91-9900112244', 'sales@circuitwave.in'),
                                                                                           (5, 'OmniDisplay & Optics Corp', 'Sector 62, Electronic City, Noida, Uttar Pradesh', 'Siddharth Verma', '+91-9811776655', 's.verma@omnidisplay.com');

-- Warehouses (Matches Warehouse.java -> @Table(name = "warehouses"))
INSERT IGNORE INTO warehouses (id, name, code) VALUES
                                                   (1, 'Navi Mumbai Central Hub', 'WH-NM-01'),
                                                   (2, 'Pune Regional Depot', 'WH-PN-02');

-- Categories (Matches Category.java -> @Table(name = "categories"))
INSERT IGNORE INTO categories (id, name) VALUES
                                             (1, 'Microcontrollers & Dev Boards'),
                                             (2, 'Sensors & Modules'),
                                             (3, 'Power & Batteries'),
                                             (4, 'Displays & Optics'),
                                             (5, 'Computer Peripherals');

-- ==========================================
-- 2. CHILD TABLES (Depends on Warehouses & Categories)
-- ==========================================

-- Shelves (Matches Shelf.java -> @Table(name = "shelves"), warehouse_id)
INSERT IGNORE INTO shelves (id, name, max_capacity, warehouse_id) VALUES
                                                                            (1, 'Shelf-A1', 500, 1),
                                                                            (2, 'Shelf-A2', 500, 1),
                                                                            (3, 'Shelf-B1', 300, 1),
                                                                            (4, 'Shelf-P1', 400, 2);

-- Items (Matches Item.java -> @Table(name = "items"), category_id)
INSERT IGNORE INTO items (id, name, sku, price, category_id) VALUES
                                                                 (1, 'ESP32-WROOM-32 DevKit', 'MCU-ESP32-01', 450.00, 1),
                                                                 (2, 'Raspberry Pi 5 8GB', 'MCU-RPI5-08', 7800.00, 1),
                                                                 (3, 'DHT22 Temperature & Humidity Sensor', 'SNS-DHT22-02', 280.00, 2),
                                                                 (4, 'LM2596 DC-DC Buck Converter', 'PWR-LM2596-05', 110.00, 3),
                                                                 (5, '0.96 Inch I2C OLED Display', 'DSP-OLED96-01', 240.00, 4),
                                                                 (6, 'USB-C 7-in-1 Docking Hub', 'PER-USBC7-09', 1850.00, 5);

-- ==========================================
-- 3. LEAF TABLES (Depends on Shelves & Items)
-- ==========================================

-- Inventories (Matches Inventory.java -> @Table(name = "inventories"), shelf_id, item_id, item_quantity)
INSERT IGNORE INTO inventory (id, shelf_id, item_id, item_quantity) VALUES
                                                                          (1, 1, 1, 120),
                                                                          (2, 1, 2, 25),
                                                                          (3, 2, 3, 200),
                                                                          (4, 2, 4, 350),
                                                                          (5, 3, 5, 150),
                                                                          (6, 4, 6, 60);
