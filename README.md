# Spring Boot Razorpay Payment Gateway Integration

 Project Overview
This project demonstrates the integration of the Razorpay Payment Gateway with a Spring Boot application using REST APIs.

The application allows users to create payment orders and perform test transactions using Razorpay Test Mode.

---

 Features
- Razorpay Payment Gateway Integration
- Order Creation API
- Test Payment Support
- Secure API Key Configuration
- REST API Implementation
- Backend Payment Processing

---

Tech Stack
- Java
- Spring Boot
- Razorpay Java SDK
- REST API
- Maven

---

 Project Structure
src/main/java
- Controller
- Service
- Configuration

src/main/resources
- application.properties

---

Setup Instructions

1. Clone the repository
2. Open project in Spring Tool Suite / IntelliJ
3. Add your Razorpay Test Key and Secret in application.properties

```properties
razorpay.key=YOUR_KEY
razorpay.secret=YOUR_SECRET
```

4. Run the Spring Boot application
5. Test APIs using Postman

---

API Endpoint

### Create Order
POST /createOrder

---

## 💳 Razorpay Test Mode
This project uses Razorpay Test Mode for payment testing.


## 👩‍💻 Author
Akanksha Desai
