# 🛒 Merchant Product Management System (JPA)

## 📌 Overview
This is a backend mini project built using **Java and JPA (Hibernate)**.  
The application manages merchants and their products with support for CRUD operations and authentication.

---

## 🚀 Features

### 👤 Merchant Management
- Register new merchant
- Update merchant details
- Find merchant by ID
- Login using:
  - Email & Password
  - Phone & Password

### 📦 Product Management
- Add product to a merchant
- Update product details
- Find products by:
  - Merchant ID
  - Brand
  - Category

---

## 🏗️ Project Structure

- merchant-product-app
   - controller
     - |--MerchantProductController.java
 
   - dao
     - ├── MerchantDao.java
     - └── ProductDao.java

   - dto
     - ├──Merchant.java
     - └── Product.java
 
  - resources
  - persistence.xml
 

---

## 🔄 Application Flow

1. User provides input through Controller  
2. Controller creates DTO (Entity object)  
3. DAO layer processes request using JPA  
4. EntityManager interacts with database  
5. Result is returned to Controller  
6. Output is displayed to user  

---

## ⚙️ Technologies Used

- Java  
- JPA (Hibernate)  
- MySQL (or any relational DB)  
- Maven  

---

## 🧠 Key Concepts

- Object Relational Mapping (ORM)  
- EntityManager & EntityTransaction  
- JPQL (Java Persistence Query Language)  
- Layered Architecture (Controller → DAO → DTO)  

---

## ⚠️ Limitations

- Console-based application (no UI) 
- No Service layer  
- Basic exception handling  

---

## ▶️ How to Run

1. Clone the repository  
2. Open in Eclipse/IDE  
3. Configure `persistence.xml` with your DB  
4. Run `MerchantProductController.java`  
5. Use console menu to perform operations  

---

## 🎯 Conclusion

This project demonstrates core backend development concepts using JPA, including CRUD operations and layered architecture. It serves as a strong foundation for building enterprise-level applications.

---

## 👨‍💻 Author
Vinay (Java Backend Developer)
