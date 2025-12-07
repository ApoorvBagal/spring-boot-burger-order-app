# Spring Boot Food Order Management System

A simple Spring Boot REST API for managing burger orders.  
This project supports full CRUD operations: create, read, update, and delete orders.

---

## 🚀 Features

- Create new burger orders
- Automatically calculate price based on burger type
- Fetch all orders or a specific order by ID
- Update an existing order
- Delete an order
- Custom exception when burger type is invalid
- Uses:
  - Spring Boot
  - Spring Data JPA
  - H2/MySQL (depending on your setup)
  - DTO + Entity separation
  - Postman for testing

---

## 🛠 Technologies Used

- **Java 17** (or whichever you're using)
- **Spring Boot**
- **Spring Data JPA**
- **Spring Web**
- **H2/MySQL**
- **Maven**

---

## 📌 Endpoints

### **Create Order**
`POST /orders`
- Body: `OrderBean`
- Saves a new order with auto price calculation.

### **Get All Orders**
`GET /orders`

### **Get Order By ID**
`GET /orders/{id}`

### **Update Order**
`PUT /orders/{id}`
- Body: `OrderBean`
- Updates an existing order.

### **Delete Order**
`DELETE /orders/{id}`

---

## 🧪 Testing

Use **Postman** or **curl**:

### Example: Create Order
```bash
curl -X POST http://localhost:8080/orders \
-H "Content-Type: application/json" \
-d '{"burgerName":"veg burger","quantity":2}'
