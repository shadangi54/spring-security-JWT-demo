# Spring Security JWT Demo

A Spring Boot REST API demonstrating JWT-based authentication and employee management.

## Features
- JWT authentication (login, signup)
- CRUD operations for Employee resource
- In-memory employee data

## Prerequisites
- Java 17+
- Maven

## Setup
1. Clone the repository:
   ```
   git clone https://github.com/yourusername/spring-security-JWT-demo.git
   cd spring-security-JWT-demo
   ```
2. Build and run:
   ```
   mvn clean install
   mvn spring-boot:run
   ```

## API Endpoints

| Method | Endpoint                      | Description                |
|--------|-------------------------------|----------------------------|
| POST   | `/auth/login`                 | Login, get JWT token       |
| POST   | `/auth/signup`                | Register new user          |
| GET    | `/api/getEmployees`           | List all employees         |
| POST   | `/api/addEmployee`            | Add a new employee         |
| PUT    | `/api/updateRole`             | Update employee role       |
| DELETE | `/api/deleteEmployee/{id}`    | Delete employee by ID      |

## Example Employee JSON
```json
{
  "id": 4,
  "name": "David",
  "role": "Designer"
}
```

## Example User JSON (for login/signup)
```json
{
  "username": "user1",
  "password": "pass123"
}
```

## Testing with cURL (Postman Import)

### 1. Signup
```
curl -X POST http://localhost:8080/auth/signup \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"pass123"}'
```

### 2. Login
```
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"pass123"}'
```

> The login response will include a JWT token. Use this token for the following requests:

### 3. Get All Employees
```
curl -X GET http://localhost:8080/api/getEmployees \
  -H "Authorization: Bearer <JWT_TOKEN>"
```

### 4. Add Employee
```
curl -X POST http://localhost:8080/api/addEmployee \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <JWT_TOKEN>" \
  -d '{"id":4,"name":"David","role":"Designer"}'
```

### 5. Update Employee Role
```
curl -X PUT http://localhost:8080/api/updateRole \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <JWT_TOKEN>" \
  -d '{"id":2,"name":"Bob","role":"Lead Manager"}'
```

### 6. Delete Employee
```
curl -X DELETE http://localhost:8080/api/deleteEmployee/2 \
  -H "Authorization: Bearer <JWT_TOKEN>"
```

## Notes
- Replace `<JWT_TOKEN>` with the token received from the login endpoint.
- All employee data is stored in-memory and resets on application restart.
- You can import these cURL commands directly into Postman for testing.
