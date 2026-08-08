# 🔎 AI Document Search

A full-stack **AI Document Search application** that allows users to upload PDF documents, automatically extract their text, store document information in MySQL, and search documents using keywords.

The project is built using **Spring Boot, React, MySQL, and Apache PDFBox**.

---

## ✨ Features

- 📄 Upload PDF documents
- 📁 Store uploaded files locally
- 📝 Automatically extract text from PDF files
- 💾 Store document metadata in MySQL
- 🔍 Search extracted document text using keywords
- ⚡ REST APIs using Spring Boot
- 🎨 React-based frontend
- 📱 Responsive and user-friendly interface
- 🗄️ MySQL database integration
- 📑 View matching documents and extracted content

---

## 🛠️ Technologies Used

### Backend

- Java 17
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL
- Apache PDFBox 3.0.5
- Maven
- Lombok

### Frontend

- React
- Vite
- JavaScript
- HTML
- CSS
- npm

### Database

- MySQL 8

---

## 🏗️ Project Structure

```text
AI search document/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/
│   │       │       └── aisearchdoc/
│   │       │           └── backend/
│   │       │               ├── controller/
│   │       │               ├── entity/
│   │       │               ├── repository/
│   │       │               └── service/
│   │       │
│   │       └── resources/
│   │           └── application.properties
│   │
│   ├── uploads/
│   ├── pom.xml
│   └── README.md
│
└── frontend/
    ├── src/
    │   ├── App.jsx
    │   ├── App.css
    │   └── main.jsx
    │
    ├── package.json
    └── vite.config.js

##🚀 Setup & Execution

**### Backend**
To initiate the backend service, navigate to the backend directory and execute the following commands:

```bash
cd backend
mvn spring-boot:run
```

**### Frontend**
To initialize and run the frontend application, navigate to the frontend directory and execute the following commands:

```bash
cd frontend
npm install
npm run dev
```
