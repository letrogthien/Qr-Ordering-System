# Order System - Monolithic Modular Architecture

## Project Structure

This project follows a **Monolithic Modular Architecture** pattern, organizing code by business modules while maintaining a single deployable application.

### Architecture Overview

```
order-system/
├── src/main/java/com/JRobusta/order_system/
│   ├── OrderSystemApplication.java          # Main Spring Boot application
│   │
│   ├── config/                               # Configuration classes
│   │   ├── JacksonConfig.java               # JSON serialization config
│   │   ├── JpaConfig.java                   # JPA/Database config
│   │   └── MapperConfig.java                # MapStruct config
│   │
│   ├── common/                               # Shared components
│   │   ├── enums/                           # Shared enumerations
│   │   │   ├── BankAccountStatus.java
│   │   │   ├── OrderItemStatus.java
│   │   │   ├── OrderStatus.java
│   │   │   ├── PaymentMethod.java
│   │   │   ├── PaymentStatus.java
│   │   │   ├── SessionStatus.java
│   │   │   ├── StoreStatus.java
│   │   │   └── TableStatus.java
│   │   │
│   │   └── mapper/                          # MapStruct mappers
│   │       ├── AuditLogMapper.java
│   │       ├── DeviceMapper.java
│   │       ├── InvoiceMapper.java
│   │       ├── OrderItemMapper.java
│   │       ├── OrderItemSnapshotMapper.java
│   │       ├── OrderMapper.java
│   │       ├── PaymentMapper.java
│   │       ├── ProductMapper.java
│   │       ├── ProductVariantMapper.java
│   │       ├── RoleMapper.java
│   │       ├── SessionMapper.java
│   │       ├── StoreBankMapper.java
│   │       ├── StoreMapper.java
│   │       ├── StoreTableMapper.java
│   │       ├── StoreUserMapper.java
│   │       └── UserMapper.java
│   │
│   └── module/                              # Business modules
│       │
│       ├── audit/                           # Audit logging module
│       │   ├── entity/AuditLog.java
│       │   ├── dto/AuditLogDTO.java
│       │   └── repository/AuditLogRepository.java
│       │
│       ├── invoice/                         # Invoice management
│       │   ├── entity/Invoice.java
│       │   ├── dto/InvoiceDTO.java
│       │   └── repository/InvoiceRepository.java
│       │
│       ├── order/                           # Order management
│       │   ├── entity/
│       │   │   ├── Order.java
│       │   │   ├── OrderItem.java
│       │   │   └── OrderItemSnapshot.java
│       │   ├── dto/
│       │   │   ├── OrderDTO.java
│       │   │   ├── OrderItemDTO.java
│       │   │   └── OrderItemSnapshotDTO.java
│       │   └── repository/
│       │       ├── OrderRepository.java
│       │       ├── OrderItemRepository.java
│       │       └── OrderItemSnapshotRepository.java
│       │
│       ├── payment/                         # Payment processing
│       │   ├── entity/Payment.java
│       │   ├── dto/PaymentDTO.java
│       │   └── repository/PaymentRepository.java
│       │
│       ├── product/                         # Product catalog
│       │   ├── entity/
│       │   │   ├── Product.java
│       │   │   └── ProductVariant.java
│       │   ├── dto/
│       │   │   ├── ProductDTO.java
│       │   │   └── ProductVariantDTO.java
│       │   └── repository/
│       │       ├── ProductRepository.java
│       │       └── ProductVariantRepository.java
│       │
│       ├── session/                         # Session management
│       │   ├── entity/
│       │   │   ├── Session.java
│       │   │   └── Device.java
│       │   ├── dto/
│       │   │   ├── SessionDTO.java
│       │   │   └── DeviceDTO.java
│       │   └── repository/
│       │       ├── SessionRepository.java
│       │       └── DeviceRepository.java
│       │
│       ├── store/                           # Store/Merchant management
│       │   ├── entity/
│       │   │   ├── Store.java
│       │   │   ├── StoreBank.java
│       │   │   └── StoreUser.java
│       │   ├── dto/
│       │   │   ├── StoreDTO.java
│       │   │   ├── StoreBankDTO.java
│       │   │   └── StoreUserDTO.java
│       │   └── repository/
│       │       ├── StoreRepository.java
│       │       ├── StoreBankRepository.java
│       │       └── StoreUserRepository.java
│       │
│       ├── table/                           # Table management
│       │   ├── entity/StoreTable.java
│       │   ├── dto/StoreTableDTO.java
│       │   └── repository/StoreTableRepository.java
│       │
│       └── user/                            # User & Role management
│           ├── entity/
│           │   ├── User.java
│           │   └── Role.java
│           ├── dto/
│           │   ├── UserDTO.java
│           │   └── RoleDTO.java
│           └── repository/
│               ├── UserRepository.java
│               └── RoleRepository.java
│
└── src/main/resources/
    └── application.properties               # Application configuration
```

## Technologies Used

- **Java 21**
- **Spring Boot 4.0.0**
  - Spring Data JPA
  - Spring Security
  - Spring Validation
  - Spring Web MVC
  - Spring WebSocket
  - Spring Data Redis
- **MapStruct 1.5.5.Final** - Entity/DTO mapping
- **Lombok** - Boilerplate code reduction
- **MySQL** - Database
- **Jackson** - JSON serialization

## Database Schema

The application uses the following main entities:

- **Store** - Merchant/restaurant information
- **StoreBank** - Bank account details for stores
- **User** - User accounts
- **Role** - User roles
- **StoreUser** - Association between users and stores with roles
- **StoreTable** - Tables in a store
- **Session** - Active customer sessions at tables
- **Device** - Customer devices connected to sessions
- **Product** - Menu items
- **ProductVariant** - Product variations (sizes, options)
- **Order** - Customer orders
- **OrderItem** - Line items in orders
- **OrderItemSnapshot** - Price/product snapshots for historical accuracy
- **Payment** - Payment transactions
- **Invoice** - Generated invoices
- **AuditLog** - System audit trail

## Key Features

### Modular Organization
- Each business domain is isolated in its own module
- Clear separation of concerns
- Easy to understand and maintain

### Entity-DTO Separation
- All entities have corresponding DTOs
- MapStruct handles automatic mapping
- Sensitive fields (passwords, tokens, PINs) are excluded from DTOs

### JPA Repositories
- Custom query methods for common operations
- Leverages Spring Data JPA for data access
- Type-safe repository interfaces

### Configuration
- Centralized configuration in `config/` package
- JPA configuration for repository scanning
- Jackson configuration for JSON handling
- MapStruct configuration for mapper scanning

## Getting Started

### Prerequisites
- Java 21 or higher
- Maven
- MySQL 8.0+

### Database Setup

1. Execute the SQL script to create the database:
```bash
mysql -u root -p < order_system.sql
```

2. Update database credentials in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/order_system
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Build & Run

1. Clean and compile:
```bash
./mvnw clean compile
```

2. Run the application:
```bash
./mvnw spring-boot:run
```

## MapStruct Mappers

All MapStruct mappers are located in `common.mapper` package and are automatically discovered by Spring. They handle:

- Entity to DTO conversion
- DTO to Entity conversion
- Nested object ID mapping (e.g., `store.id` → `storeId`)
- Exclusion of sensitive fields

## Notes

- The application uses UUID (CHAR(36)) for primary keys
- Timestamps are automatically managed by JPA (`@CreationTimestamp`, `@UpdateTimestamp`)
- Enum values are stored as strings in the database
- Prices are stored in cents (Integer) to avoid floating-point precision issues
- Sensitive fields (passwordHash, tokenHash, pinHash) are never exposed in DTOs

## Next Steps

To extend this application, you can add:
- Service layer for business logic
- Controller layer for REST APIs
- Exception handling
- Security configuration
- Validation logic
- Unit and integration tests

