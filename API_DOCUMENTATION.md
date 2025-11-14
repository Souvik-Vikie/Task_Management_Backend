# Task Management API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication
Currently, this API does not require authentication. Future versions will include JWT-based authentication.

---

## Endpoints

### 1. Get All Tasks

**GET** `/tasks`

Returns a list of all tasks in the system.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "title": "Complete Spring Boot Tutorial",
    "description": "Learn Spring Boot fundamentals and build REST APIs",
    "status": "IN_PROGRESS",
    "priority": "HIGH",
    "createdAt": "2025-11-14T10:30:00",
    "updatedAt": "2025-11-14T10:30:00",
    "dueDate": "2025-11-21T23:59:59"
  }
]
```

---

### 2. Get Task by ID

**GET** `/tasks/{id}`

Returns a specific task by its ID.

**Parameters:**
- `id` (path parameter) - Task ID

**Response:** `200 OK`
```json
{
  "id": 1,
  "title": "Complete Spring Boot Tutorial",
  "description": "Learn Spring Boot fundamentals and build REST APIs",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "createdAt": "2025-11-14T10:30:00",
  "updatedAt": "2025-11-14T10:30:00",
  "dueDate": "2025-11-21T23:59:59"
}
```

**Error Response:** `404 Not Found`
```json
{
  "status": 404,
  "message": "Task not found with id: 999",
  "timestamp": "2025-11-14T10:30:00"
}
```

---

### 3. Create Task

**POST** `/tasks`

Creates a new task.

**Request Body:**
```json
{
  "title": "New Task",
  "description": "Task description",
  "status": "PENDING",
  "priority": "MEDIUM",
  "dueDate": "2025-11-30T23:59:59"
}
```

**Required Fields:**
- `title` (string) - Task title (required, not blank)

**Optional Fields:**
- `description` (string) - Task description
- `status` (enum) - Task status (default: PENDING)
  - Values: `PENDING`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`
- `priority` (enum) - Task priority (default: MEDIUM)
  - Values: `LOW`, `MEDIUM`, `HIGH`, `URGENT`
- `dueDate` (datetime) - Due date in ISO format

**Response:** `201 Created`
```json
{
  "id": 6,
  "title": "New Task",
  "description": "Task description",
  "status": "PENDING",
  "priority": "MEDIUM",
  "createdAt": "2025-11-14T10:30:00",
  "updatedAt": "2025-11-14T10:30:00",
  "dueDate": "2025-11-30T23:59:59"
}
```

**Validation Error:** `400 Bad Request`
```json
{
  "title": "Title is required"
}
```

---

### 4. Update Task

**PUT** `/tasks/{id}`

Updates an existing task.

**Parameters:**
- `id` (path parameter) - Task ID

**Request Body:**
```json
{
  "title": "Updated Task Title",
  "description": "Updated description",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueDate": "2025-11-30T23:59:59"
}
```

**Response:** `200 OK`
```json
{
  "id": 1,
  "title": "Updated Task Title",
  "description": "Updated description",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "createdAt": "2025-11-14T10:30:00",
  "updatedAt": "2025-11-14T15:45:00",
  "dueDate": "2025-11-30T23:59:59"
}
```

**Error Response:** `404 Not Found`
```json
{
  "status": 404,
  "message": "Task not found with id: 999",
  "timestamp": "2025-11-14T15:45:00"
}
```

---

### 5. Delete Task

**DELETE** `/tasks/{id}`

Deletes a task by its ID.

**Parameters:**
- `id` (path parameter) - Task ID

**Response:** `204 No Content`

**Error Response:** `404 Not Found`
```json
{
  "status": 404,
  "message": "Task not found with id: 999",
  "timestamp": "2025-11-14T15:45:00"
}
```

---

### 6. Get Tasks by Status

**GET** `/tasks/status/{status}`

Returns all tasks with the specified status.

**Parameters:**
- `status` (path parameter) - Task status
  - Values: `PENDING`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`

**Example:** `/tasks/status/PENDING`

**Response:** `200 OK`
```json
[
  {
    "id": 2,
    "title": "Review Pull Requests",
    "description": "Review and merge pending pull requests",
    "status": "PENDING",
    "priority": "MEDIUM",
    "createdAt": "2025-11-14T10:30:00",
    "updatedAt": "2025-11-14T10:30:00",
    "dueDate": "2025-11-16T23:59:59"
  }
]
```

---

### 7. Get Tasks by Priority

**GET** `/tasks/priority/{priority}`

Returns all tasks with the specified priority.

**Parameters:**
- `priority` (path parameter) - Task priority
  - Values: `LOW`, `MEDIUM`, `HIGH`, `URGENT`

**Example:** `/tasks/priority/HIGH`

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "title": "Complete Spring Boot Tutorial",
    "description": "Learn Spring Boot fundamentals",
    "status": "IN_PROGRESS",
    "priority": "HIGH",
    "createdAt": "2025-11-14T10:30:00",
    "updatedAt": "2025-11-14T10:30:00",
    "dueDate": "2025-11-21T23:59:59"
  }
]
```

---

### 8. Search Tasks by Title

**GET** `/tasks/search?title={searchTerm}`

Searches for tasks by title (case-insensitive).

**Query Parameters:**
- `title` (string) - Search term

**Example:** `/tasks/search?title=spring`

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "title": "Complete Spring Boot Tutorial",
    "description": "Learn Spring Boot fundamentals",
    "status": "IN_PROGRESS",
    "priority": "HIGH",
    "createdAt": "2025-11-14T10:30:00",
    "updatedAt": "2025-11-14T10:30:00",
    "dueDate": "2025-11-21T23:59:59"
  }
]
```

---

## Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Request successful |
| 201 | Created - Resource created successfully |
| 204 | No Content - Resource deleted successfully |
| 400 | Bad Request - Invalid input or validation error |
| 404 | Not Found - Resource not found |
| 500 | Internal Server Error - Server error |

---

## Data Models

### Task Object

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| id | Long | Auto-generated | Unique task identifier |
| title | String | Yes | Task title |
| description | String | No | Detailed task description |
| status | Enum | No (default: PENDING) | Current task status |
| priority | Enum | No (default: MEDIUM) | Task priority level |
| createdAt | DateTime | Auto-generated | Task creation timestamp |
| updatedAt | DateTime | Auto-updated | Last update timestamp |
| dueDate | DateTime | No | Task due date |

### Status Enum Values
- `PENDING` - Task is pending and not started
- `IN_PROGRESS` - Task is currently being worked on
- `COMPLETED` - Task has been completed
- `CANCELLED` - Task has been cancelled

### Priority Enum Values
- `LOW` - Low priority task
- `MEDIUM` - Medium priority task
- `HIGH` - High priority task
- `URGENT` - Urgent task requiring immediate attention

---

## Error Handling

All error responses follow this format:

```json
{
  "status": 404,
  "message": "Error message describing what went wrong",
  "timestamp": "2025-11-14T15:45:00"
}
```

Validation errors return a map of field names to error messages:

```json
{
  "title": "Title is required",
  "priority": "Invalid priority value"
}
```

---

## Rate Limiting

Currently, there are no rate limits. This may change in future versions.

---

## Testing with cURL

### Create a Task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "description": "This is a test",
    "priority": "HIGH"
  }'
```

### Get All Tasks
```bash
curl http://localhost:8080/api/tasks
```

### Update a Task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Title",
    "status": "COMPLETED"
  }'
```

### Delete a Task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

---

## Postman Collection

A Postman collection is available for testing all endpoints. Import the collection and start testing immediately.

---

**Last Updated:** November 14, 2025
