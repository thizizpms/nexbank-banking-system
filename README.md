# 🏦 NexBank — Full Stack Banking System

<div align="center">

![NexBank Banner](https://img.shields.io/badge/NexBank-Banking%20System-3b82f6?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.14-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-23-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![H2](https://img.shields.io/badge/H2-Database-0000FF?style=for-the-badge&logo=h2&logoColor=white)
![HTML](https://img.shields.io/badge/HTML5-CSS3-E34F26?style=for-the-badge&logo=html5&logoColor=white)

**A modern, full-stack banking dashboard built with Java Spring Boot REST API and a stunning dark-themed frontend.**

[Features](#-features) • [Tech Stack](#-tech-stack) • [Getting Started](#-getting-started) • [API Endpoints](#-api-endpoints) • [Screenshots](#-screenshots)

</div>

---

## ✨ Features

### 🎨 Frontend
- 🌙 **Dark / Light Mode** toggle
- 🎉 **Confetti animation** when creating accounts
- 📊 **Pie chart** — Savings vs Current account distribution
- 📈 **Bar chart** — Balance overview per account
- 🕐 **Transaction history** — last 10 transactions
- ✏️ **Edit account** name with modal popup
- 🗑 **Delete account** with confirmation
- 🔍 **Search accounts** by name in real-time
- 🔃 **Sort accounts** by ID, Name, or Balance
- ⚡ **Animated number counters** on stats
- 💀 **Loading skeletons** instead of plain spinners
- 🖨 **Export / Print** accounts as PDF
- 🔄 **Auto refresh** every 5 seconds (real-time)

### ⚙️ Backend
- ✅ Create new bank accounts
- ✅ Get account by ID
- ✅ Get all accounts
- ✅ Deposit money
- ✅ Withdraw money (with balance validation)
- ✅ Delete account
- ✅ Update account name
- ✅ H2 in-memory database
- ✅ JPA / Hibernate ORM
- ✅ RESTful API design

---

## 🛠 Tech Stack

| Layer | Technology |
|-------|-----------|
| **Backend** | Java 23, Spring Boot 3.5.14 |
| **Database** | H2 In-Memory Database |
| **ORM** | Spring Data JPA + Hibernate |
| **Frontend** | HTML5, CSS3, Vanilla JavaScript |
| **Charts** | Chart.js |
| **Build Tool** | Maven |
| **IDE** | IntelliJ IDEA |

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 17+ installed
- Maven (comes with IntelliJ)
- IntelliJ IDEA (recommended)

### Installation

**1. Clone the repository:**
```bash
git clone https://github.com/thizizpms/nexbank-banking-system.git
```

**2. Open in IntelliJ IDEA:**
```
File → Open → Select the cloned folder
```

**3. Wait for Maven to download dependencies**

**4. Run the application:**
```
Click the ▶ Run button or press Shift + F10
```

**5. Open your browser:**
```
http://localhost:8081
```

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/accounts/create` | Create a new account |
| `GET` | `/accounts` | Get all accounts |
| `GET` | `/accounts/{id}` | Get account by ID |
| `PUT` | `/accounts/{id}/deposit?amount=` | Deposit money |
| `PUT` | `/accounts/{id}/withdraw?amount=` | Withdraw money |
| `PUT` | `/accounts/{id}/update?ownerName=` | Update account name |
| `DELETE` | `/accounts/{id}` | Delete account |

### Example Request — Create Account:
```json
POST /accounts/create
Content-Type: application/json

{
  "ownerName": "Prathibha",
  "accountType": "SAVINGS",
  "balance": 10000
}
```

### Example Response:
```json
{
  "id": 1,
  "ownerName": "Prathibha",
  "accountType": "SAVINGS",
  "balance": 10000.0
}
```

---

## 📁 Project Structure

```
banking-system/
├── src/
│   ├── main/
│   │   ├── java/com/banking/banking_system/
│   │   │   ├── controller/
│   │   │   │   └── AccountController.java    ← REST API endpoints
│   │   │   ├── model/
│   │   │   │   └── Account.java              ← Entity/Model
│   │   │   ├── repository/
│   │   │   │   └── AccountRepository.java    ← Database layer
│   │   │   ├── service/
│   │   │   │   └── AccountService.java       ← Business logic
│   │   │   └── BankingSystemApplication.java ← Main class
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html                ← Frontend dashboard
│   │       └── application.properties        ← App configuration
└── pom.xml                                   ← Maven dependencies
```

---

## ⚙️ Configuration

`src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:h2:mem:bankingdb
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=create-drop
server.port=8081
```

### H2 Database Console:
```
http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:bankingdb
Username: SA
Password: (leave empty)
```

---

## 🎓 About

This project was built as part of an **industry internship** at **CampusPe** during the **VIII Semester of AI & ML** at **PES Institute of Technology & Management**.

Built to demonstrate full-stack Java development skills using Spring Boot REST API with a modern frontend dashboard.

---

## 👩‍💻 Author

**Prathibha**
- GitHub: [@thizizpms](https://github.com/thizizpms)
- Institution: PES Institute of Technology & Management
- USN: 4PM22AI035

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

<div align="center">

**⭐ Star this repo if you found it helpful!**

Made with ❤️ using Java Spring Boot

</div>
