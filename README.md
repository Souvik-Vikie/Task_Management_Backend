# Task Management REST API

A simple yet powerful REST API for managing tasks built with Spring Boot, Java 17, and H2 database.

## Features

- ✅ Create, Read, Update, Delete (CRUD) operations for tasks
- ✅ Filter tasks by status and priority
- ✅ Search tasks by title
- ✅ Input validation
- ✅ Global exception handling
- ✅ H2 in-memory database
- ✅ RESTful API design

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database**
- **Maven**
- **Lombok**

## Project Structure

```
task-management-api/
├── src/
│   ├── main/
│   │   ├── java/com/taskapi/
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── dto/              # Data Transfer Objects
│   │   │   ├── exception/        # Exception Handlers
│   │   │   ├── model/            # Entity Models
│   │   │   ├── repository/       # JPA Repositories
│   │   │   ├── service/          # Business Logic
│   │   │   └── TaskManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/task-management-api.git
cd task-management-api
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The API will start on `http://localhost:8080`

## API Endpoints

### Task Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| POST | `/api/tasks` | Create new task |
| PUT | `/api/tasks/{id}` | Update task |
| DELETE | `/api/tasks/{id}` | Delete task |
| GET | `/api/tasks/status/{status}` | Get tasks by status |
| GET | `/api/tasks/priority/{priority}` | Get tasks by priority |
| GET | `/api/tasks/search?title={title}` | Search tasks by title |

### Task Status Values
- `PENDING`
- `IN_PROGRESS`
- `COMPLETED`
- `CANCELLED`

### Priority Values
- `LOW`
- `MEDIUM`
- `HIGH`
- `URGENT`

## Sample API Requests

### Create a Task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Complete project documentation",
    "description": "Write comprehensive README and API docs",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2025-11-30T23:59:59"
  }'
```

### Get All Tasks
```bash
curl http://localhost:8080/api/tasks
```

### Get Task by ID
```bash
curl http://localhost:8080/api/tasks/1
```

### Update a Task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Complete project documentation",
    "description": "Write comprehensive README and API docs",
    "status": "IN_PROGRESS",
    "priority": "HIGH"
  }'
```

### Delete a Task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

### Get Tasks by Status
```bash
curl http://localhost:8080/api/tasks/status/PENDING
```

### Search Tasks
```bash
curl "http://localhost:8080/api/tasks/search?title=project"
```

## H2 Database Console

Access the H2 console at: `http://localhost:8080/h2-console`

**Connection Details:**
- JDBC URL: `jdbc:h2:mem:taskdb`
- Username: `sa`
- Password: (leave empty)

## Task Model

```json
{
  "id": 1,
  "title": "Task title",
  "description": "Task description",
  "status": "PENDING",
  "priority": "MEDIUM",
  "createdAt": "2025-11-14T10:30:00",
  "updatedAt": "2025-11-14T10:30:00",
  "dueDate": "2025-11-30T23:59:59"
}
```

## Error Handling

The API includes comprehensive error handling with appropriate HTTP status codes:

- `200 OK` - Successful GET/PUT requests
- `201 Created` - Successful POST requests
- `204 No Content` - Successful DELETE requests
- `400 Bad Request` - Validation errors
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server errors

## Future Enhancements

- [ ] Add user authentication and authorization
- [ ] Implement pagination for task listing
- [ ] Add task categories/tags
- [ ] Include file attachments
- [ ] Add email notifications
- [ ] Implement task assignments to users
- [ ] Add PostgreSQL support for production

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License.

## Author

VikieLala
- GitHub: [@VikieLala](https://github.com/VikieLala)

## Acknowledgments

- Spring Boot Documentation
- Spring Data JPA
- H2 Database

---

**Happy Coding! 🚀**
