# 🚀 Quick Start Guide

Get the TodoList Manager running in 5 minutes!

## Prerequisites Check

```bash
# Java 17+ installed?
java -version

# Maven installed?
mvn -version
```

If either command fails, install Java 17 JDK and Maven 3.6+ first.

## 1️⃣ Navigate to Project

```bash
cd c:\Users\VISHWAA\OneDrive\Desktop\xml
```

## 2️⃣ Build the Project

```bash
mvn clean install
```

This will:
- Download dependencies
- Compile Java code
- Package the application

**Expected output ends with:**
```
BUILD SUCCESS
```

## 3️⃣ Run the Application

```bash
mvn spring-boot:run
```

**You should see:**
```
Tomcat started on port(s): 8080
Started TodoListManagerApplication in X.XXX seconds
```

## 4️⃣ Open in Browser

Go to: `http://localhost:8080`

You'll be redirected to the login page.

## 5️⃣ Create Account & Start Using

### Register
1. Click "Register here"
2. Fill in the form:
   - Full Name: `John Doe`
   - Username: `johndoe`
   - Email: `john@example.com`
   - Password: `password123`
3. Click "Register"

### Login
1. Use your credentials:
   - Username: `johndoe`
   - Password: `password123`
2. Click "Login"

### Create Your First Todo
1. Click "➕ Add New Todo"
2. Fill in:
   - Title: `My First Todo`
   - Priority: `High`
   - Due Date: (optional)
3. Click "Add Todo"

### See Dashboard Features
- View statistics (Total, Completed, Remaining)
- Click filters to view by status or priority
- Click "Edit" to modify a todo
- Click "Delete" to remove a todo
- Click "XML" to export as XML

## 🔌 Stop the Application

Press `Ctrl+C` in the terminal where the app is running.

## 📁 Project Structure

```
xml/
├── pom.xml                    # Dependencies
├── README.md                  # Full documentation
├── src/main/
│   ├── java/com/todolist/
│   │   ├── controller/        # Web endpoints
│   │   ├── entity/            # Database models
│   │   ├── service/           # Business logic
│   │   ├── repository/        # Database access
│   │   └── util/              # XML utilities
│   ├── webapp/WEB-INF/jsp/    # Web pages
│   └── resources/             # Config & schemas
└── src/test/                  # Unit tests (ready)
```

## 🌐 Default Access

- **Application**: http://localhost:8080
- **Login Page**: http://localhost:8080/login
- **Register Page**: http://localhost:8080/register
- **Dashboard**: http://localhost:8080/dashboard (after login)

## 📊 Database

Default: **H2 (In-Memory)**
- Auto-created on startup
- Data cleared on restart (for testing)

**For Production (MySQL):**
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todolistdb
spring.datasource.username=root
spring.datasource.password=yourpassword
```

## 🎯 Core Features

✅ **User Management**
- Registration with email
- Secure login (BCrypt)
- Session management

✅ **Todo Management**
- Create, read, update, delete
- Priority levels (Low/Medium/High)
- Due dates
- Mark complete/incomplete
- Filter by status or priority

✅ **XML Support**
- Export todos to XML
- XPath queries
- XML validation (DTD & XSD)
- XML to object conversion

## 🐛 Common Issues

### Port 8080 Already in Use
Edit `src/main/resources/application.properties`:
```properties
server.port=8081
```

### Build Fails
```bash
mvn clean -U install
```

### JSP Pages Not Showing
- Verify `tomcat-embed-jasper` is in pom.xml
- Restart application
- Clear browser cache (Ctrl+Shift+Delete)

### Database Errors
- For H2: Should work automatically
- For MySQL: Verify connection string, username, password
- Create database: `CREATE DATABASE todolistdb;`

## 📚 Learn More

- **Full Guide**: Read [README.md](README.md)
- **Building/Deployment**: [BUILD_AND_RUN_GUIDE.md](BUILD_AND_RUN_GUIDE.md)
- **XML Features**: [XML_PROCESSING_GUIDE.md](XML_PROCESSING_GUIDE.md)
- **API Reference**: [API_DOCUMENTATION.md](API_DOCUMENTATION.md)
- **Complete Overview**: [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)

## 🔥 Next Steps

1. ✅ Create a test account
2. ✅ Add multiple todos with different priorities
3. ✅ Test filtering and search
4. ✅ Export todos to XML
5. ✅ Read the full documentation
6. ✅ Customize the application
7. ✅ Deploy to production

## 💡 Pro Tips

**Export Data:**
```
Click "Export All as XML" to download all todos
Click "XML" on individual todo to get single export
```

**Keyboard Shortcuts:**
- `Tab` - Navigate between form fields
- `Enter` - Submit form
- `Ctrl+L` - Jump to address bar (browser)

**Filtering:**
- All todos: `/dashboard`
- Completed: `/todo/filter?filter=completed`
- High priority: `/todo/filter?filter=high`
- Incomplete: `/todo/filter?filter=incomplete`

## 📞 Need Help?

1. Check the full documentation files
2. Review the API documentation
3. Check application logs in console
4. Verify database connection
5. Try clearing browser cache and cookies

## ✨ Development Mode (Optional)

For faster development with auto-reload:

1. Add Spring DevTools to pom.xml:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>
```

2. Rebuild and run:
```bash
mvn clean spring-boot:run
```

Now changes are auto-reloaded!

## 🎓 Learning Resources

- **Spring Boot**: https://spring.io/projects/spring-boot
- **JSP**: https://www.oracle.com/java/technologies/jsp.html
- **JPA**: https://en.wikipedia.org/wiki/Jakarta_Persistence
- **XPath**: https://www.w3.org/TR/xpath/
- **Maven**: https://maven.apache.org/

---

**You're all set!** 🎉

Happy coding! 💻
