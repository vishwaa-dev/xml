# TodoList Manager - Spring Boot Application

A comprehensive TodoList Manager built with Spring Boot, featuring XML processing, XPath queries, JDBC operations, JSP views, and user authentication with login and registration.

## Technology Stack

- **Framework**: Spring Boot 3.1.5
- **Language**: Java 17
- **Database**: H2 (Development) / MySQL (Production)
- **ORM**: JPA/Hibernate
- **Data Access**: JDBC, Spring Data JPA
- **View Layer**: JSP (Java Server Pages)
- **XML Processing**: DOM Parser, SAX Parser, XPath, Saxon
- **Build Tool**: Maven
- **Security**: BCrypt Password Encoding
- **Server**: Embedded Tomcat

## Features

### User Management
- ✅ User Registration with email validation
- ✅ Secure Login with BCrypt password encryption
- ✅ Session management
- ✅ User profile management

### Todo Management
- ✅ Create, Read, Update, Delete todos
- ✅ Priority levels (High, Medium, Low)
- ✅ Due date tracking
- ✅ Mark todos as completed
- ✅ Filter todos by status and priority
- ✅ Todo statistics dashboard

### XML Support
- ✅ Export todos to XML format
- ✅ XPath queries for XML data
- ✅ XML Schema validation (XSD)
- ✅ DTD validation
- ✅ XML parsing utilities
- ✅ Convert todos to XML with full metadata

### Additional Features
- ✅ Responsive UI with modern styling
- ✅ Date range filtering
- ✅ Comprehensive logging
- ✅ Error handling and validation

## Project Structure

```
todolist-manager/
├── src/
│   ├── main/
│   │   ├── java/com/todolist/
│   │   │   ├── TodoListManagerApplication.java
│   │   │   ├── config/
│   │   │   │   └── ApplicationConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── TodoController.java
│   │   │   │   └── DashboardController.java
│   │   │   ├── entity/
│   │   │   │   ├── User.java
│   │   │   │   └── TodoItem.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   └── TodoItemRepository.java
│   │   │   ├── service/
│   │   │   │   ├── UserService.java
│   │   │   │   └── TodoItemService.java
│   │   │   └── util/
│   │   │       ├── XMLParser.java
│   │   │       └── TodoXMLConverter.java
│   │   ├── webapp/WEB-INF/jsp/
│   │   │   ├── login.jsp
│   │   │   ├── register.jsp
│   │   │   ├── dashboard.jsp
│   │   │   ├── add-todo.jsp
│   │   │   └── edit-todo.jsp
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── config/
│   │       │   └── application-config.xml
│   │       ├── schemas/
│   │       │   ├── todos.dtd
│   │       │   └── todos.xsd
│   │       └── sample-data/
│   │           └── todos-sample.xml
│   └── test/java/
└── pom.xml
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Git

## Installation

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/todolist-manager.git
cd todolist-manager
```

### 2. Build the Project
```bash
mvn clean install
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Configuration

### Database Configuration (H2 - Default)
The application uses H2 database by default for development. Configuration is in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:todolistdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
```

### Database Configuration (MySQL - Production)
Uncomment the following in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todolistdb
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

Create database:
```sql
CREATE DATABASE todolistdb;
```

## Usage

### 1. Register a New Account
- Navigate to `http://localhost:8080/register`
- Enter your full name, username, email, and password
- Click "Register"

### 2. Login
- Go to `http://localhost:8080/login`
- Enter your username and password
- Click "Login"

### 3. Create Todos
- Click "Add New Todo" button
- Fill in the title, description (optional), priority, and due date (optional)
- Click "Add Todo"

### 4. Manage Todos
- **Edit**: Click the "Edit" button to modify a todo
- **Delete**: Click the "Delete" button to remove a todo
- **Complete**: Check the "Completed" checkbox in edit view
- **Filter**: Use filter buttons to view todos by status or priority

### 5. Export to XML
- Click "Export All as XML" to download all todos as XML
- Click "XML" button on individual todo to get single todo as XML

## API Endpoints

### Authentication
- `GET /login` - Show login page
- `POST /login` - Process login
- `GET /register` - Show registration page
- `POST /register` - Process registration
- `GET /logout` - Logout

### Todo Management
- `GET /dashboard` - Show dashboard
- `GET /todo/add` - Show add todo form
- `POST /todo/add` - Create new todo
- `GET /todo/edit/{id}` - Show edit form
- `POST /todo/edit/{id}` - Update todo
- `GET /todo/delete/{id}` - Delete todo
- `GET /todo/filter?filter={type}` - Filter todos

### XML Operations
- `GET /todo/xml/{id}` - Get single todo as XML
- `GET /todo/xml-all` - Get all todos as XML

## XML Processing Examples

### Parsing XML
```java
import com.todolist.util.XMLParser;
import org.w3c.dom.Document;

// Parse XML from file
Document doc = XMLParser.parseXMLFile("todos.xml");

// Query using XPath
String titleXPath = "//todo[1]/title/text()";
String firstTitle = XMLParser.queryXPathString(doc, titleXPath);

// Get all high priority todos
String highPriorityXPath = "//todo[priority='HIGH']";
NodeList highPriorityTodos = XMLParser.queryXPath(doc, highPriorityXPath);
```

### Converting Todo to XML
```java
import com.todolist.util.TodoXMLConverter;
import com.todolist.entity.TodoItem;

// Single todo to XML string
String xmlString = TodoXMLConverter.todoToXMLString(todoItem);

// List of todos to XML string
String xmlString = TodoXMLConverter.todosToXMLString(todoList);
```

## XML Schema and DTD

### DTD Validation
The `todos.dtd` file defines the structure of todo XML:
- Requires `id`, `title`, `description`, `completed`, `priority`, `dueDate`, `createdAt`
- `priority` must be HIGH, MEDIUM, or LOW
- `completed` must be true or false

### XSD Validation
The `todos.xsd` file provides XML Schema validation with:
- Type restrictions for each element
- Required and optional elements
- Priority enumeration (LOW, MEDIUM, HIGH)

## XPath Examples

```
// Get all todos
//todo

// Get todos with HIGH priority
//todo[priority='HIGH']

// Get first todo's title
//todo[1]/title

// Get count of completed todos
count(//todo[completed='true'])

// Get all descriptions
//todo/description

// Get todos with specific due date
//todo[dueDate='2026-05-15T18:00:00']
```

## Database Schema

### Users Table
```sql
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    full_name VARCHAR(255),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
```

### Todo Items Table
```sql
CREATE TABLE todo_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    is_completed BOOLEAN DEFAULT FALSE,
    priority VARCHAR(50),
    due_date TIMESTAMP,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

## Security

- Passwords are encrypted using BCrypt
- Session timeout: 30 minutes
- CSRF protection ready (can be enabled)
- SQL injection prevention via JPA/Prepared Statements
- XML XXE attack prevention configured in parser

## Troubleshooting

### Port Already in Use
If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### Database Connection Issues
- Ensure MySQL is running (for production)
- Check database credentials in `application.properties`
- Verify database exists and user has proper permissions

### JSP Pages Not Displaying
- Ensure `tomcat-embed-jasper` dependency is included
- Check view prefix/suffix in `application.properties`
- Verify JSP files are in correct directory

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support, email support@todolistmanager.com or open an issue in the repository.

## Changelog

### Version 1.0.0 (2026-04-28)
- Initial release
- User registration and login
- Todo CRUD operations
- XML export functionality
- XPath query support
- Priority and status filtering
- Responsive UI

## Future Enhancements

- [ ] Email notifications for due dates
- [ ] Team collaboration features
- [ ] Mobile app integration
- [ ] Advanced analytics and reports
- [ ] Dark mode UI
- [ ] REST API with JSON support
- [ ] WebSocket real-time updates
- [ ] Two-factor authentication
