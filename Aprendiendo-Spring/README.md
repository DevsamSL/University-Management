# University Management System

A web application for managing university data including students, subjects, books, and accounts — with role-based access control.

## Features

- **Student management** — create, read, update, and delete student records
- **Subject management** — manage academic subjects and assignments
- **Book management** — library catalog and book tracking
- **Account management** — handle student accounts and payments
- **Role-based access control** — three roles with different permissions
- **Basic authentication** — secured endpoints using Spring Security

## Roles & Permissions

| Role | Students | Books | Subjects | Accounts |
|---|---|---|---|---|
| Admin | ✅ | ✅ | ✅ | ✅ |
| Coordinator | ✅ | ✅ | ✅ | ✅ |
| Librarian | ✅ | ✅ | ❌ | ❌ |

## Tech Stack

- **Backend:** Java 21, Spring Boot 3.3, Spring Security, Spring Data JPA
- **Database:** PostgreSQL
- **Frontend:** Angular, Node.js
- **Build tool:** Maven

## Getting Started

### Prerequisites

- Java 21
- Node.js 22
- PostgreSQL
- Maven

### Backend Setup

1. Clone the repository
   ```bash
   git clone https://github.com/DevsamSL/University-Management.git
   ```

2. Create a PostgreSQL database named `university`

3. Configure your credentials in `application.properties`
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/university
   spring.datasource.username=YOUR_USERNAME
   spring.datasource.password=YOUR_PASSWORD
   ```

4. Run the application
   ```bash
   ./mvnw spring-boot:run
   ```

### Frontend Setup

1. Navigate to the frontend folder
   ```bash
   cd frontend
   ```

2. Install dependencies
   ```bash
   npm install
   ```

3. Start the development server
   ```bash
   ng serve
   ```

4. Open your browser at `http://localhost:4200`

## API Endpoints

| Method | Endpoint | Description | Role Required |
|---|---|---|---|
| POST | `/api/v1/login` | Authenticate user | Public |
| GET | `/api/v1/students` | Get all students | Any |
| POST | `/api/v1/students` | Create student | Admin, Coordinator |
| GET | `/api/v1/books` | Get all books | Any |
| POST | `/api/v1/books` | Create book | Admin, Librarian |
| GET | `/api/v1/subjects` | Get all subjects | Any |
| GET | `/api/v1/accounts` | Get all accounts | Admin, Coordinator |

## Known Limitations & Planned Improvements

- [ ] Move user credentials from in-memory to database
- [ ] Add Angular route guards to protect frontend pages
- [ ] Implement JWT authentication
- [ ] Add pagination to list endpoints
- [ ] Deploy to cloud (Railway or Render)

## Author

**Samuel** — [GitHub](https://github.com/DevsamSL)
