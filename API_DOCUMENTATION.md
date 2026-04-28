# API Documentation

## Base URL

```
http://localhost:8080
```

## Authentication Endpoints

### 1. Login Page
Display the login form.

**Request:**
```
GET /login
```

**Response:**
```
HTML Page - Login Form
```

---

### 2. User Login
Authenticate user with credentials.

**Request:**
```
POST /login
Content-Type: application/x-www-form-urlencoded

username=johndoe&password=password123
```

**Success Response (302 Redirect):**
```
Location: /dashboard
Set-Cookie: JSESSIONID=...
```

**Error Response (200 OK):**
```
HTML Page - Login Form with error message
error: "Invalid username or password"
```

---

### 3. Registration Page
Display the registration form.

**Request:**
```
GET /register
```

**Response:**
```
HTML Page - Registration Form
```

---

### 4. User Registration
Create a new user account.

**Request:**
```
POST /register
Content-Type: application/x-www-form-urlencoded

username=newuser&email=user@example.com&password=pwd123&fullName=John Doe
```

**Success Response (302 Redirect):**
```
Location: /login?success=true
```

**Error Response (200 OK):**
```
HTML Page - Registration Form with error message
error: "Username already exists"
```

**Possible Errors:**
- `Username already exists`
- `Email already exists`

---

### 5. Logout
Invalidate user session.

**Request:**
```
GET /logout
```

**Response (302 Redirect):**
```
Location: /login
Set-Cookie: JSESSIONID=; Max-Age=0
```

---

## Dashboard Endpoints

### 6. Dashboard
Display user's todo items and statistics.

**Request:**
```
GET /dashboard
```

**Response:**
```
HTML Page - Dashboard with:
- User welcome message
- Statistics (Total, Completed, Remaining todos)
- List of all todos
- Action buttons (Add, Export, Filter)
```

**Session Requirement:** Must be logged in, otherwise redirects to `/login`

---

## Todo Management Endpoints

### 7. Add Todo Page
Display the form to add a new todo.

**Request:**
```
GET /todo/add
```

**Response:**
```
HTML Page - Add Todo Form
```

**Session Requirement:** Must be logged in

---

### 8. Create Todo
Create a new todo item.

**Request:**
```
POST /todo/add
Content-Type: application/x-www-form-urlencoded

title=Complete Documentation
&description=Write comprehensive docs
&priority=high
&dueDate=2026-05-15T18:00:00
```

**Parameters:**
- `title` (string, required): Todo title
- `description` (string, optional): Detailed description
- `priority` (string, required): One of `low`, `medium`, `high`
- `dueDate` (datetime, optional): Due date in ISO format

**Success Response (302 Redirect):**
```
Location: /dashboard
```

**Error Response (200 OK):**
```
HTML Page - Add Todo Form with error message
error: "Failed to add todo: ..."
```

**Session Requirement:** Must be logged in

---

### 9. Edit Todo Page
Display the form to edit a todo.

**Request:**
```
GET /todo/edit/{id}
```

**Path Parameters:**
- `id` (number): Todo item ID

**Response:**
```
HTML Page - Edit Todo Form with current todo data
```

**Session Requirement:** Must be logged in and own the todo

**Error Response:**
```
Redirect to /dashboard if todo not found or doesn't belong to user
```

---

### 10. Update Todo
Update an existing todo item.

**Request:**
```
POST /todo/edit/{id}
Content-Type: application/x-www-form-urlencoded

title=Updated Title
&description=Updated description
&priority=medium
&dueDate=2026-05-20T18:00:00
&completed=on
```

**Path Parameters:**
- `id` (number): Todo item ID

**Parameters:**
- `title` (string, required): Updated title
- `description` (string, optional): Updated description
- `priority` (string, required): One of `low`, `medium`, `high`
- `dueDate` (datetime, optional): Updated due date
- `completed` (boolean, optional): Whether todo is completed

**Success Response (302 Redirect):**
```
Location: /dashboard
```

**Session Requirement:** Must be logged in and own the todo

---

### 11. Delete Todo
Delete a todo item.

**Request:**
```
GET /todo/delete/{id}
```

**Path Parameters:**
- `id` (number): Todo item ID to delete

**Success Response (302 Redirect):**
```
Location: /dashboard
```

**Session Requirement:** Must be logged in and own the todo

---

### 12. Filter Todos
Filter todos by status or priority.

**Request:**
```
GET /todo/filter?filter={filterType}
```

**Query Parameters:**
- `filter` (string): One of:
  - `all` - All todos (default)
  - `completed` - Completed todos only
  - `incomplete` - Incomplete todos only
  - `high` - High priority todos
  - `medium` - Medium priority todos
  - `low` - Low priority todos

**Response:**
```
HTML Page - Dashboard with filtered todos
```

**Examples:**
```
GET /todo/filter?filter=completed
GET /todo/filter?filter=high
GET /todo/filter?filter=incomplete
```

**Session Requirement:** Must be logged in

---

## XML Export Endpoints

### 13. Export Single Todo as XML
Export a todo item in XML format.

**Request:**
```
GET /todo/xml/{id}
```

**Path Parameters:**
- `id` (number): Todo item ID

**Success Response (200 OK):**
```
Content-Type: application/xml

<?xml version="1.0" encoding="UTF-8"?>
<todo>
    <id>1</id>
    <title>Complete Documentation</title>
    <description>Write comprehensive docs</description>
    <completed>false</completed>
    <priority>HIGH</priority>
    <dueDate>2026-05-15T18:00:00</dueDate>
    <createdAt>2026-04-28T10:00:00</createdAt>
</todo>
```

**Error Response (401 Unauthorized):**
```
If user is not logged in
```

**Error Response (404 Not Found):**
```
If todo doesn't exist or doesn't belong to user
```

**Error Response (500 Internal Server Error):**
```
If XML conversion fails
```

**Session Requirement:** Must be logged in and own the todo

---

### 14. Export All Todos as XML
Export all user's todos in XML format.

**Request:**
```
GET /todo/xml-all
```

**Success Response (200 OK):**
```
Content-Type: application/xml

<?xml version="1.0" encoding="UTF-8"?>
<todos>
    <todo>
        <id>1</id>
        <title>Task 1</title>
        <description>Description 1</description>
        <completed>false</completed>
        <priority>HIGH</priority>
        <dueDate>2026-05-15T18:00:00</dueDate>
        <createdAt>2026-04-28T10:00:00</createdAt>
    </todo>
    <todo>
        <id>2</id>
        <title>Task 2</title>
        <description>Description 2</description>
        <completed>true</completed>
        <priority>MEDIUM</priority>
        <dueDate>2026-05-20T18:00:00</dueDate>
        <createdAt>2026-04-28T11:00:00</createdAt>
    </todo>
</todos>
```

**Error Response (401 Unauthorized):**
```
If user is not logged in
```

**Error Response (500 Internal Server Error):**
```
If XML conversion fails
```

**Session Requirement:** Must be logged in

---

## Request/Response Examples

### Example 1: Complete User Registration Flow

**Step 1: GET /register**
```
Response: Registration form HTML
```

**Step 2: POST /register**
```
Request:
POST /register HTTP/1.1
Host: localhost:8080
Content-Type: application/x-www-form-urlencoded

fullName=John+Doe&username=johndoe&email=john@example.com&password=password123

Response:
HTTP/1.1 302 Found
Location: /login?success=true
```

**Step 3: GET /login?success=true**
```
Response: Login form with success message
```

---

### Example 2: Login and Create Todo

**Step 1: POST /login**
```
Request:
POST /login HTTP/1.1
Host: localhost:8080
Content-Type: application/x-www-form-urlencoded

username=johndoe&password=password123

Response:
HTTP/1.1 302 Found
Location: /dashboard
Set-Cookie: JSESSIONID=ABC123DEF456
```

**Step 2: GET /dashboard**
```
Request:
GET /dashboard HTTP/1.1
Host: localhost:8080
Cookie: JSESSIONID=ABC123DEF456

Response: Dashboard HTML with user's todos
```

**Step 3: POST /todo/add**
```
Request:
POST /todo/add HTTP/1.1
Host: localhost:8080
Content-Type: application/x-www-form-urlencoded
Cookie: JSESSIONID=ABC123DEF456

title=My+First+Todo&description=Test+description&priority=high&dueDate=2026-05-15T18:00:00

Response:
HTTP/1.1 302 Found
Location: /dashboard
```

---

### Example 3: Export Todo as XML

```
Request:
GET /todo/xml/1 HTTP/1.1
Host: localhost:8080
Cookie: JSESSIONID=ABC123DEF456

Response:
HTTP/1.1 200 OK
Content-Type: application/xml
Content-Length: 342

<?xml version="1.0" encoding="UTF-8"?>
<todo>
    <id>1</id>
    <title>My First Todo</title>
    <description>Test description</description>
    <completed>false</completed>
    <priority>HIGH</priority>
    <dueDate>2026-05-15T18:00:00</dueDate>
    <createdAt>2026-04-28T10:30:45</createdAt>
</todo>
```

---

## Status Codes

| Code | Meaning | Usage |
|------|---------|-------|
| 200 | OK | Successful page display or GET request |
| 302 | Found | Successful form submission (redirect) |
| 400 | Bad Request | Invalid form data |
| 401 | Unauthorized | User not logged in |
| 404 | Not Found | Resource not found |
| 500 | Server Error | Internal server error |

---

## Session Management

All endpoints requiring authentication use HTTP sessions.

**Session Creation:**
- Created on successful login
- Cookie name: `JSESSIONID`
- Default timeout: 30 minutes

**Session Termination:**
- Automatic timeout after 30 minutes of inactivity
- Manual logout via GET /logout

---

## Error Handling

### Validation Errors

```html
<div class="error">
    Registration failed: Username already exists
</div>
```

### Database Errors

```html
<div class="error">
    An error occurred: Database connection failed
</div>
```

### XML Export Errors

```
HTTP/1.1 500 Internal Server Error
Content-Type: application/xml

Error converting to XML
```

---

## Rate Limiting

Currently no rate limiting implemented. For production, consider:
- Implement rate limiting middleware
- Configure maximum requests per IP
- Add CSRF token validation

---

## Security Headers

Consider adding to production:
- `X-Frame-Options: DENY`
- `X-Content-Type-Options: nosniff`
- `X-XSS-Protection: 1; mode=block`
- `Content-Security-Policy: default-src 'self'`

---

## CORS Configuration

Currently not configured. To enable CORS:

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/todo/**")
            .allowedOrigins("*")
            .allowedMethods("GET", "POST");
    }
}
```

---

## API Versioning

Current version: **v1** (base URL)

Future versions could use:
- `/api/v1/todo`
- `/api/v2/todo`

---

## Documentation Updates

This API documentation reflects the current state of the application.
For the latest updates, refer to the README.md and XML_PROCESSING_GUIDE.md files.
