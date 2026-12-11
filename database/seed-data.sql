-- ==========================================
-- 1. PARENT TABLES (No Foreign Keys)
-- ==========================================

-- Warehouse (No @Table -> defaults to 'warehouse', columns: warehouse_id, warehouse_name, warehouse_code)
INSERT IGNORE INTO warehouse (warehouse_id, warehouse_name, warehouse_code) VALUES
(1, 'Navi Mumbai Central Hub', 'WH-NM-01'),
(2, 'Pune Regional Depot', 'WH-PN-02');

-- Categories (@Table(name = "categories"), columns: id, name)
INSERT IGNORE INTO categories (id, name) VALUES
(1, 'Microcontrollers & Dev Boards'),
(2, 'Sensors & Modules'),
(3, 'Power & Batteries'),
(4, 'Displays & Optics'),
(5, 'Computer Peripherals');

-- ==========================================
-- 2. CHILD TABLES (Depends on Warehouse & Categories)
-- ==========================================

-- Shelves (@Table(name = "shelves"), columns: shelf_id, shelf_name, max_capacity, warehouse_id)
INSERT IGNORE INTO shelves (shelf_id, shelf_name, max_capacity, warehouse_id) VALUES
(1, 'Shelf-A1', 500, 1),
(2, 'Shelf-A2', 600, 1),
(3, 'Shelf-B1', 300, 1),
(4, 'Shelf-P1', 400, 2);

-- Items (@Table(name = "items"), columns: item_id, item_name, sku, item_price, category_id)
INSERT IGNORE INTO items (item_id, item_name, sku, item_price, category_id) VALUES
(1, 'ESP32-WROOM-32 DevKit', 'MCU-ESP32-01', 450.00, 1),
(2, 'Raspberry Pi 5 8GB', 'MCU-RPI5-08', 7800.00, 1),
(3, 'DHT22 Temperature & Humidity Sensor', 'SNS-DHT22-02', 280.00, 2),
(4, 'LM2596 DC-DC Buck Converter', 'PWR-LM2596-05', 110.00, 3),
(5, '0.96 Inch I2C OLED Display', 'DSP-OLED96-01', 240.00, 4),
(6, 'USB-C 7-in-1 Docking Hub', 'PER-USBC7-09', 1850.00, 5);

-- ==========================================
-- 3. LEAF TABLES (Depends on Shelves & Items)
-- ==========================================

-- Inventory (No @Table -> defaults to 'inventory', columns: inventory_id, shelf_id, item_id, item_quantity)
INSERT IGNORE INTO inventory (inventory_id, shelf_id, item_id, item_quantity) VALUES
(1, 1, 1, 120),
(2, 1, 2, 25),
(3, 2, 3, 200),
(4, 2, 4, 150),
(5, 3, 5, 150),
(6, 4, 6, 60);
