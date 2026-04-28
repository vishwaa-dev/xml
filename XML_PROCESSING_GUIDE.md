# XML Processing Guide

## Overview

The TodoList Manager includes comprehensive XML processing capabilities with support for:
- XML parsing (DOM and SAX)
- XPath queries
- XML Schema (XSD) validation
- DTD validation
- XML to/from Java object conversion

## XML Utilities

### XMLParser Class

Located in `com.todolist.util.XMLParser`, this utility class provides methods for XML operations.

#### Parse XML

```java
// From String
Document doc = XMLParser.parseXMLString(xmlString);

// From File
Document doc = XMLParser.parseXMLFile("/path/to/file.xml");
```

#### Query with XPath

```java
// Get all nodes matching expression
NodeList nodes = XMLParser.queryXPath(doc, "//todo");

// Get single node
Node node = XMLParser.queryXPathNode(doc, "//todo[1]");

// Get string value
String title = XMLParser.queryXPathString(doc, "//todo[1]/title/text()");

// Get number value
Double count = XMLParser.queryXPathNumber(doc, "count(//todo)");
```

#### Convert to String

```java
String xmlString = XMLParser.documentToString(doc);
```

#### Validation

```java
// Validate against DTD
boolean isValid = XMLParser.validateXMLwithDTD("file.xml");
```

### TodoXMLConverter Class

Located in `com.todolist.util.TodoXMLConverter`, this utility converts between TodoItem objects and XML.

#### Single Todo to XML

```java
String xmlString = TodoXMLConverter.todoToXMLString(todoItem);
```

Output:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<todo>
    <id>1</id>
    <title>Complete Project</title>
    <description>Finish the project implementation</description>
    <completed>false</completed>
    <priority>HIGH</priority>
    <dueDate>2026-05-15T18:00:00</dueDate>
    <createdAt>2026-04-28T10:00:00</createdAt>
</todo>
```

#### List of Todos to XML

```java
String xmlString = TodoXMLConverter.todosToXMLString(todoList);
```

Output:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<todos>
    <todo>
        <id>1</id>
        <title>Task 1</title>
        ...
    </todo>
    <todo>
        <id>2</id>
        <title>Task 2</title>
        ...
    </todo>
</todos>
```

## XPath Query Examples

### Basic Queries

```xpath
# Select all todo elements
//todo

# Select first todo
//todo[1]

# Select todos by attribute
//todo[@id='1']

# Select todo title
//todo/title

# Select all titles from all todos
//todo/title/text()
```

### Filtering

```xpath
# Select high priority todos
//todo[priority='HIGH']

# Select completed todos
//todo[completed='true']

# Select todos created after specific date
//todo[createdAt > '2026-04-28T10:00:00']

# Select todos with due date
//todo[dueDate != '']
```

### Functions

```xpath
# Count todos
count(//todo)

# Count high priority todos
count(//todo[priority='HIGH'])

# Get last todo
//todo[last()]

# Get position of specific todo
//todo[title='Complete Project']/position()

# Concatenate string values
concat(//todo[1]/title, ' - ', //todo[1]/priority)
```

### Complex Queries

```xpath
# Find todos that are incomplete and high priority
//todo[completed='false' and priority='HIGH']

# Find todos that are either low priority or completed
//todo[priority='LOW' or completed='true']

# Find todos assigned to specific user (if extended schema)
//todo[userId='123']

# Get all unique priorities
//todo/priority[not(. = preceding::priority)]
```

## XML Schema (XSD)

The `todos.xsd` schema defines:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<xs:schema xmlns:xs="http://www.w3.org/2001/XMLSchema">
    
    <xs:simpleType name="PriorityType">
        <xs:restriction base="xs:string">
            <xs:enumeration value="LOW"/>
            <xs:enumeration value="MEDIUM"/>
            <xs:enumeration value="HIGH"/>
        </xs:restriction>
    </xs:simpleType>

    <xs:element name="todos">
        <xs:complexType>
            <xs:sequence>
                <xs:element name="todo" type="TodoType" maxOccurs="unbounded"/>
            </xs:sequence>
        </xs:complexType>
    </xs:element>

    <xs:complexType name="TodoType">
        <xs:sequence>
            <xs:element name="id" type="xs:integer"/>
            <xs:element name="title" type="xs:string"/>
            <xs:element name="description" type="xs:string" minOccurs="0"/>
            <xs:element name="completed" type="xs:boolean"/>
            <xs:element name="priority" type="PriorityType"/>
            <xs:element name="dueDate" type="xs:dateTime" minOccurs="0"/>
            <xs:element name="createdAt" type="xs:dateTime"/>
        </xs:sequence>
    </xs:complexType>
</xs:schema>
```

## DTD (Document Type Definition)

The `todos.dtd` file defines:

```dtd
<!ELEMENT todos (todo+)>
<!ELEMENT todo (id, title, description, completed, priority, dueDate, createdAt)>
<!ELEMENT id (#PCDATA)>
<!ELEMENT title (#PCDATA)>
<!ELEMENT description (#PCDATA)>
<!ELEMENT completed (#PCDATA)>
<!ELEMENT priority (#PCDATA)>
<!ELEMENT dueDate (#PCDATA)>
<!ELEMENT createdAt (#PCDATA)>

<!ATTLIST todo
    id ID #REQUIRED
    status (pending|completed|archived) "pending">
```

## Sample Valid XML

```xml
<?xml version="1.0" encoding="UTF-8"?>
<todos>
    <todo id="1" status="pending">
        <id>1</id>
        <title>Complete Project Documentation</title>
        <description>Write comprehensive documentation</description>
        <completed>false</completed>
        <priority>HIGH</priority>
        <dueDate>2026-05-15T18:00:00</dueDate>
        <createdAt>2026-04-28T10:00:00</createdAt>
    </todo>

    <todo id="2" status="completed">
        <id>2</id>
        <title>Setup Database</title>
        <description>Configure MySQL for production</description>
        <completed>true</completed>
        <priority>HIGH</priority>
        <dueDate>2026-04-28T17:00:00</dueDate>
        <createdAt>2026-04-25T10:00:00</createdAt>
    </todo>
</todos>
```

## Java Code Examples

### Example 1: Parse and Query Todos

```java
import com.todolist.util.XMLParser;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

public class TodoXMLDemo {
    public static void main(String[] args) throws Exception {
        // Parse XML file
        Document doc = XMLParser.parseXMLFile("todos.xml");
        
        // Get all todos
        NodeList allTodos = XMLParser.queryXPath(doc, "//todo");
        System.out.println("Total todos: " + allTodos.getLength());
        
        // Get high priority todos
        NodeList highPriority = XMLParser.queryXPath(doc, "//todo[priority='HIGH']");
        System.out.println("High priority todos: " + highPriority.getLength());
        
        // Get first todo's title
        String firstTitle = XMLParser.queryXPathString(doc, "//todo[1]/title/text()");
        System.out.println("First todo: " + firstTitle);
    }
}
```

### Example 2: Export Todo as XML

```java
import com.todolist.util.TodoXMLConverter;
import com.todolist.entity.TodoItem;

public class ExportDemo {
    public static void main(String[] args) throws Exception {
        // Assuming you have a TodoItem object
        TodoItem todo = new TodoItem();
        todo.setId(1L);
        todo.setTitle("Sample Task");
        // ... set other properties
        
        // Convert to XML string
        String xmlString = TodoXMLConverter.todoToXMLString(todo);
        System.out.println(xmlString);
    }
}
```

### Example 3: Validate XML

```java
import com.todolist.util.XMLParser;

public class ValidateDemo {
    public static void main(String[] args) {
        // Validate against DTD
        boolean isValid = XMLParser.validateXMLwithDTD("todos.xml");
        
        if (isValid) {
            System.out.println("XML is valid according to DTD");
        } else {
            System.out.println("XML validation failed");
        }
    }
}
```

## REST API for XML Export

### Get Single Todo as XML
```
GET /todo/xml/{id}
Content-Type: application/xml

Example:
GET /todo/xml/1
```

Response:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<todo>
    <id>1</id>
    <title>Complete Project</title>
    ...
</todo>
```

### Get All Todos as XML
```
GET /todo/xml-all
Content-Type: application/xml

Example:
GET /todo/xml-all
```

Response:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<todos>
    <todo>...</todo>
    <todo>...</todo>
    ...
</todos>
```

## Advanced XPath Techniques

### Axes

```xpath
# Parent axis
//todo/parent::todos

# Ancestor axis
//title/ancestor::*

# Following-sibling axis
//priority/following-sibling::dueDate

# Preceding-sibling axis
//completed/preceding-sibling::priority

# Descendant axis
//todos/descendant::*
```

### Predicates

```xpath
# Numeric predicate
//todo[1]
//todo[2]
//todo[last()]
//todo[last()-1]

# String predicate
//todo[title='Complete Project']
//todo[priority!='LOW']

# Boolean predicate
//todo[completed='true' and priority='HIGH']
```

### Operators

```xpath
# Arithmetic
//todo[position() mod 2 = 0]  # Even positions

# Comparison
//todo[dueDate > '2026-05-01']
//todo[id <= 5]

# Logical
//todo[priority='HIGH' or priority='MEDIUM']
```

## Security Considerations

1. **XXE (XML External Entity) Protection**: The parser is configured to prevent XXE attacks
2. **DTD Validation**: Only enabled when explicitly called
3. **Input Validation**: All user input should be validated before processing
4. **Output Encoding**: XML output is automatically encoded as UTF-8

## Performance Tips

1. **Use Specific XPath Expressions**: More specific expressions are faster
   - ✅ Good: `//todo[priority='HIGH']/title`
   - ❌ Slow: `//todo//title`

2. **Cache Parsed Documents**: Don't parse the same XML multiple times

3. **Use Appropriate Query Method**: 
   - Use `queryXPathString()` for string values
   - Use `queryXPathNumber()` for counts
   - Use `queryXPath()` for multiple nodes

## Troubleshooting

### Common Issues

1. **XPath Expression Returns Empty**
   - Check namespace declarations if using namespaced XML
   - Verify element names match exactly (case-sensitive)
   - Check XPath syntax with online validator

2. **Parser Throws Exception**
   - Ensure XML is well-formed
   - Check for special characters that need escaping
   - Verify file path is correct

3. **Performance Issues with Large XML**
   - Consider using SAX parser instead of DOM for very large files
   - Use XPath to select only needed elements
   - Consider streaming XML for memory efficiency

## References

- [W3C XPath Documentation](https://www.w3.org/TR/xpath/)
- [W3C XML Schema](https://www.w3.org/XML/Schema)
- [DTD Tutorial](https://www.w3.org/TR/xml/#sec-prolog-dtd)
- [Saxon XPath Processor](https://www.saxonica.com/)
