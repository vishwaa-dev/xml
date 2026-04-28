# Build and Run Guide

## Prerequisites

- **Java Development Kit (JDK)**: Version 17 or higher
- **Apache Maven**: Version 3.6.0 or higher
- **Git**: For version control
- **MySQL** (Optional): For production environment

### Check Prerequisites

```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Check Git version
git --version
```

## Building the Project

### Step 1: Navigate to Project Directory

```bash
cd c:\Users\VISHWAA\OneDrive\Desktop\xml
```

### Step 2: Clean Previous Build

```bash
mvn clean
```

This removes the `target` directory containing previous build artifacts.

### Step 3: Compile Project

```bash
mvn compile
```

This compiles all Java source files.

### Step 4: Run Tests (Optional)

```bash
mvn test
```

This runs all unit tests defined in the project.

### Step 5: Package Application

```bash
mvn package
```

This creates an executable JAR file in the `target` directory.

### Complete Build

```bash
mvn clean install
```

This performs all steps: clean, compile, test, and package.

## Running the Application

### Method 1: Maven Spring Boot Plugin

```bash
mvn spring-boot:run
```

This is the easiest way to run during development. The application will start on `http://localhost:8080`

**To stop the application**, press `Ctrl+C` in the terminal.

### Method 2: Run JAR File

After building with `mvn package`:

```bash
java -jar target/todolist-manager-1.0.0.jar
```

### Method 3: Using IDE (VS Code)

1. Open the project in VS Code
2. Install "Extension Pack for Java" extension
3. Run → Start Debugging (F5) or Run Without Debugging (Ctrl+F5)

## Configuration

### Default Configuration (H2 Database)

The application comes pre-configured to use H2 database. No additional setup needed.

### MySQL Configuration (Production)

Edit `src/main/resources/application.properties`:

```properties
# Uncomment MySQL configuration
spring.datasource.url=jdbc:mysql://localhost:3306/todolistdb
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Comment out H2 configuration
# spring.datasource.url=jdbc:h2:mem:todolistdb
# spring.datasource.driverClassName=org.h2.Driver
```

Create database:

```sql
CREATE DATABASE todolistdb;
CREATE USER 'todouser'@'localhost' IDENTIFIED BY 'secure_password';
GRANT ALL PRIVILEGES ON todolistdb.* TO 'todouser'@'localhost';
FLUSH PRIVILEGES;
```

Update credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todolistdb
spring.datasource.username=todouser
spring.datasource.password=secure_password
```

### Change Server Port

Edit `src/main/resources/application.properties`:

```properties
server.port=8081
```

### Enable Debug Logging

```properties
logging.level.com.todolist=DEBUG
logging.level.org.springframework=DEBUG
```

## First Run Walkthrough

### 1. Start the Application

```bash
mvn spring-boot:run
```

Expected output:
```
. ____ _ __ _ _
 /\\ / ___'_ __ _ _(_)_ __ __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/ ___)| |_)| | | | | || (_| | ) ) ) )
  ' |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot :: (v3.1.5)

2026-04-28 12:00:00 INFO - TodoListManagerApplication: Starting TodoListManagerApplication
2026-04-28 12:00:01 INFO - TodoListManagerApplication: Started TodoListManagerApplication in 2.345 seconds
```

### 2. Access Application

Open browser and navigate to `http://localhost:8080`

You'll be redirected to `/login`

### 3. Create Test Account

Click "Register here" link
- **Full Name**: John Doe
- **Username**: johndoe
- **Email**: john@example.com
- **Password**: password123

### 4. Login

- **Username**: johndoe
- **Password**: password123

### 5. Create First Todo

- Click "Add New Todo"
- **Title**: Complete Spring Boot Setup
- **Priority**: High
- **Due Date**: (select a date)
- Click "Add Todo"

## Troubleshooting

### Common Issues

#### 1. Build Fails - Missing Dependencies

```bash
# Clear Maven cache
mvn clean -U
mvn compile
```

#### 2. Port 8080 Already in Use

Change port in `application.properties`:
```properties
server.port=8081
```

Or kill the process:
```bash
# On Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# On Linux/Mac
lsof -i :8080
kill -9 <PID>
```

#### 3. Database Connection Error

Check database configuration in `application.properties`:
- Verify database URL is correct
- Verify username and password are correct
- Ensure database server is running (MySQL)
- For H2, it should work automatically

#### 4. JSP Pages Not Loading

Ensure in `pom.xml`:
```xml
<dependency>
    <groupId>org.apache.tomcat.embed</groupId>
    <artifactId>tomcat-embed-jasper</artifactId>
    <scope>provided</scope>
</dependency>
```

#### 5. Build Compilation Error

Ensure Java 17+ is being used:
```bash
javac -version
```

Set Java version in `application.properties`:
```properties
java.version=17
```

## Development Workflow

### 1. Make Code Changes

Edit Java files or JSP files

### 2. Restart Application

Stop the running application (Ctrl+C) and restart:
```bash
mvn spring-boot:run
```

### 3. Hot Reload (Spring Boot DevTools)

Add DevTools dependency to enable automatic restart on changes:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>
```

Then rebuild and run:
```bash
mvn clean spring-boot:run
```

## Production Deployment

### 1. Build Executable JAR

```bash
mvn clean package
```

### 2. Configure for Production

Create `application-prod.properties`:

```properties
spring.profiles.active=prod
spring.datasource.url=jdbc:mysql://prod-server:3306/todolistdb
spring.datasource.username=prod_user
spring.datasource.password=${DB_PASSWORD}
server.port=8080
logging.level.root=WARN
spring.jpa.show-sql=false
```

### 3. Run with Production Profile

```bash
java -jar target/todolist-manager-1.0.0.jar --spring.profiles.active=prod
```

### 4. Deploy to Server

Options:
- Docker container
- Traditional application server (Tomcat, Jetty)
- Cloud platform (AWS, Azure, Google Cloud)
- Linux service

### Docker Deployment Example

Create `Dockerfile`:

```dockerfile
FROM openjdk:17-slim
COPY target/todolist-manager-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:

```bash
docker build -t todolist-manager .
docker run -p 8080:8080 todolist-manager
```

## Debugging

### Enable Debug Mode in VS Code

1. Create `.vscode/launch.json`:

```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "Debug TodoList Manager",
            "request": "launch",
            "mainClass": "com.todolist.TodoListManagerApplication",
            "projectName": "todolist-manager"
        }
    ]
}
```

2. Press F5 to start debugging

### Enable Debug Logging

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--debug"
```

### View Application Logs

```bash
mvn spring-boot:run | tee app.log
```

## Performance Optimization

### 1. Increase Heap Memory

```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xmx512m -Xms256m"
```

### 2. Use Production Configuration

```properties
spring.jpa.show-sql=false
logging.level.root=WARN
spring.datasource.hikari.maximum-pool-size=20
```

### 3. Enable Caching

Add Spring Cache:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-cache</artifactId>
</dependency>
```

## Useful Maven Commands

```bash
# View dependency tree
mvn dependency:tree

# Check for outdated dependencies
mvn versions:display-dependency-updates

# Format code
mvn spotless:apply

# Generate javadoc
mvn javadoc:javadoc

# Run specific test
mvn test -Dtest=UserServiceTest

# Skip tests during build
mvn package -DskipTests
```

## Next Steps

1. Explore the XML Processing Guide for advanced XML features
2. Review the API documentation in README.md
3. Implement additional features as needed
4. Deploy to production environment
5. Set up monitoring and logging

For more help, refer to:
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Maven Documentation](https://maven.apache.org/guides/)
- [Java Documentation](https://docs.oracle.com/javase/)
