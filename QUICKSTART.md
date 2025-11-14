# Quick Start Guide

Get your Task Management API running in 5 minutes! 🚀

## Prerequisites Check

Before you begin, ensure you have:
- ✅ Java 17 or higher installed
- ✅ Maven 3.6+ installed

**Check your installations:**
```bash
java -version
mvn -version
```

## Step 1: Extract and Navigate

```bash
unzip task-management-api.zip
cd task-management-api
```

## Step 2: Build the Project

```bash
mvn clean install
```

This will:
- Download all dependencies
- Compile the code
- Run tests
- Create executable JAR

**Expected output:** BUILD SUCCESS ✅

## Step 3: Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR directly:
```bash
java -jar target/task-management-api-1.0.0.jar
```

**Look for this message:**
```
Started TaskManagementApplication in X.XXX seconds
✅ Sample data initialized successfully!
```

## Step 4: Test the API

Open a new terminal and try:

```bash
# Get all tasks
curl http://localhost:8080/api/tasks

# Create a new task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "My First Task", "priority": "HIGH"}'
```

## Step 5: Explore

### Web Interfaces

1. **H2 Database Console:** http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:taskdb`
   - Username: `sa`
   - Password: (leave empty)

2. **API Base URL:** http://localhost:8080/api/tasks

### Import Postman Collection

1. Open Postman
2. Click "Import"
3. Select `Task-Management-API.postman_collection.json`
4. Start testing all endpoints!

## Common Commands

```bash
# Build without tests
mvn clean install -DskipTests

# Run in debug mode
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug"

# Clean build
mvn clean

# Run tests only
mvn test
```

## Project Structure Overview

```
task-management-api/
├── src/main/java/com/taskapi/
│   ├── controller/          → REST endpoints
│   ├── service/             → Business logic
│   ├── repository/          → Database access
│   ├── model/               → Entity classes
│   ├── dto/                 → Data transfer objects
│   └── exception/           → Error handling
├── src/main/resources/
│   └── application.properties → Configuration
├── src/test/                → Unit tests
└── pom.xml                  → Dependencies
```

## Available Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get specific task |
| POST | `/api/tasks` | Create new task |
| PUT | `/api/tasks/{id}` | Update task |
| DELETE | `/api/tasks/{id}` | Delete task |
| GET | `/api/tasks/status/{status}` | Filter by status |
| GET | `/api/tasks/priority/{priority}` | Filter by priority |
| GET | `/api/tasks/search?title=X` | Search by title |

## Sample Data

The application comes with 5 sample tasks pre-loaded:
1. Complete Spring Boot Tutorial (IN_PROGRESS, HIGH)
2. Review Pull Requests (PENDING, MEDIUM)
3. Update Project Documentation (PENDING, LOW)
4. Fix Production Bug (IN_PROGRESS, URGENT)
5. Database Migration (COMPLETED, HIGH)

## Troubleshooting

### Port 8080 already in use
```bash
# Change port in application.properties
server.port=8081
```

### Build fails
```bash
# Clear Maven cache
mvn clean
mvn dependency:purge-local-repository
mvn clean install
```

### Can't connect to H2 console
- Ensure application is running
- Check URL: http://localhost:8080/h2-console
- Verify JDBC URL: `jdbc:h2:mem:taskdb`

## Next Steps

1. ✅ Read **README.md** for detailed documentation
2. ✅ Check **API_DOCUMENTATION.md** for endpoint details
3. ✅ Explore the code in `src/main/java/`
4. ✅ Modify and add your own features
5. ✅ Push to GitHub and share!

## Need Help?

- 📖 Check README.md for detailed information
- 📚 Review API_DOCUMENTATION.md for API specs
- 🐛 Found an issue? Open a GitHub issue
- 💡 Have a feature idea? Create a pull request!

---

**Happy Coding! 🎉**

Made with ❤️ by VikieLala
