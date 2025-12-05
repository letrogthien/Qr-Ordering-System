CREATE DATABASE IF NOT EXISTS order_system
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE order_system;

-- ===========================
-- STORE (merchant)
-- ===========================
CREATE TABLE store (
    id CHAR(36) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address VARCHAR(255),
    phone VARCHAR(30),
    status ENUM('ACTIVE','INACTIVE') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===========================
-- STORE_BANK
-- ===========================
CREATE TABLE store_bank (
    id CHAR(36) PRIMARY KEY,
    store_id CHAR(36) NOT NULL,
    bank_code VARCHAR(50),
    account_number VARCHAR(100),
    account_name VARCHAR(255),
    status ENUM('PENDING','VERIFIED','REJECTED') DEFAULT 'PENDING',
    verified_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (store_id) REFERENCES store(id) ON DELETE CASCADE
);

-- ===========================
-- USER
-- ===========================
CREATE TABLE user (
    id CHAR(36) PRIMARY KEY,
    email VARCHAR(255) UNIQUE,
    phone VARCHAR(30),
    password_hash VARCHAR(255),
    full_name VARCHAR(255),
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- ===========================
-- ROLE
-- ===========================
CREATE TABLE role (
    id CHAR(36) PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL,
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===========================
-- STORE_USER
-- ===========================
CREATE TABLE store_user (
    id CHAR(36) PRIMARY KEY,
    store_id CHAR(36) NOT NULL,
    user_id CHAR(36) NOT NULL,
    role_id CHAR(36) NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (store_id) REFERENCES store(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES role(id)
);

-- ===========================
-- STORE_TABLE
-- ===========================
CREATE TABLE store_table (
    id CHAR(36) PRIMARY KEY,
    store_id CHAR(36) NOT NULL,
    code VARCHAR(50),
    name VARCHAR(255),
    pin_enabled BOOLEAN DEFAULT FALSE,
    pin_hash VARCHAR(255),
    status ENUM('AVAILABLE','OCCUPIED') DEFAULT 'AVAILABLE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (store_id) REFERENCES store(id) ON DELETE CASCADE
);

-- ===========================
-- SESSION
-- ===========================
CREATE TABLE session (
    id CHAR(36) PRIMARY KEY,
    store_id CHAR(36) NOT NULL,
    table_id CHAR(36) NOT NULL,
    status ENUM('ACTIVE','EXPIRED','RELEASED') DEFAULT 'ACTIVE',
    started_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expired_at TIMESTAMP NULL,
    closed_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (store_id) REFERENCES store(id),
    FOREIGN KEY (table_id) REFERENCES store_table(id)
);

-- ===========================
-- DEVICE
-- ===========================
CREATE TABLE device (
    id CHAR(36) PRIMARY KEY,
    session_id CHAR(36) NOT NULL,
    device_fingerprint VARCHAR(255),
    token_hash VARCHAR(255),
    ip VARCHAR(100),
    user_agent TEXT,
    last_seen_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (session_id) REFERENCES session(id) ON DELETE CASCADE
);

-- ===========================
-- PRODUCT
-- ===========================
CREATE TABLE product (
    id CHAR(36) PRIMARY KEY,
    store_id CHAR(36) NOT NULL,
    name VARCHAR(255),
    description TEXT,
    available BOOLEAN DEFAULT TRUE,
    image_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (store_id) REFERENCES store(id) ON DELETE CASCADE
);

-- ===========================
-- PRODUCT_VARIANT
-- ===========================
CREATE TABLE product_variant (
    id CHAR(36) PRIMARY KEY,
    product_id CHAR(36) NOT NULL,
    sku VARCHAR(100),
    name VARCHAR(255),
    price_cents INT NOT NULL,
    currency VARCHAR(10) DEFAULT 'VND',
    available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES product(id) ON DELETE CASCADE
);

-- ===========================
-- ORDER_T
-- ===========================
CREATE TABLE order_t (
    id CHAR(36) PRIMARY KEY,
    session_id CHAR(36) NOT NULL,
    table_id CHAR(36) NOT NULL,
    store_id CHAR(36) NOT NULL,
    created_by_device CHAR(36),
    status ENUM('DRAFT','SUBMITTED','PREPARING','SERVED','PAID','CANCELLED') DEFAULT 'DRAFT',
    note TEXT,
    submitted_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (session_id) REFERENCES session(id),
    FOREIGN KEY (table_id) REFERENCES store_table(id),
    FOREIGN KEY (store_id) REFERENCES store(id),
    FOREIGN KEY (created_by_device) REFERENCES device(id)
);

-- ===========================
-- ORDER_ITEM
-- ===========================
CREATE TABLE order_item (
    id CHAR(36) PRIMARY KEY,
    order_id CHAR(36) NOT NULL,
    product_variant_id CHAR(36) NOT NULL,
    quantity INT NOT NULL,
    note TEXT,
    status ENUM('PENDING','PREPARING','SERVED','CANCELLED') DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES order_t(id) ON DELETE CASCADE,
    FOREIGN KEY (product_variant_id) REFERENCES product_variant(id)
);

-- ===========================
-- ORDER_ITEM_SNAPSHOT
-- ===========================
CREATE TABLE order_item_snapshot (
    id CHAR(36) PRIMARY KEY,
    order_item_id CHAR(36) NOT NULL,
    product_name VARCHAR(255),
    variant_name VARCHAR(255),
    price_cents INT,
    currency VARCHAR(10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_item_id) REFERENCES order_item(id) ON DELETE CASCADE
);

-- ===========================
-- PAYMENT
-- ===========================
CREATE TABLE payment (
    id CHAR(36) PRIMARY KEY,
    order_id CHAR(36) NOT NULL,
    store_id CHAR(36) NOT NULL,
    method ENUM('CASH','VIETQR','THIRD_PARTY'),
    amount_cents INT NOT NULL,
    currency VARCHAR(10) DEFAULT 'VND',
    status ENUM('PENDING','COMPLETED','FAILED') DEFAULT 'PENDING',
    metadata JSON,
    paid_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES order_t(id),
    FOREIGN KEY (store_id) REFERENCES store(id)
);

-- ===========================
-- INVOICE
-- ===========================
CREATE TABLE invoice (
    id CHAR(36) PRIMARY KEY,
    order_id CHAR(36) NOT NULL,
    store_id CHAR(36) NOT NULL,
    invoice_number VARCHAR(100),
    amount_cents INT NOT NULL,
    currency VARCHAR(10) DEFAULT 'VND',
    pdf_url VARCHAR(500),
    issued_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES order_t(id),
    FOREIGN KEY (store_id) REFERENCES store(id)
);

-- ===========================
-- AUDIT LOG
-- ===========================
CREATE TABLE audit_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    store_id CHAR(36),
    user_id CHAR(36),
    action VARCHAR(255),
    metadata JSON,
    ip VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (store_id) REFERENCES store(id),
    FOREIGN KEY (user_id) REFERENCES user(id)
);

