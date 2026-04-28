<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TodoList Manager - Dashboard</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }

        .header {
            background: white;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 20px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .header h1 {
            color: #333;
        }

        .user-info {
            display: flex;
            align-items: center;
            gap: 20px;
        }

        .user-info span {
            color: #666;
        }

        .logout-btn {
            padding: 8px 16px;
            background: #667eea;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
            font-size: 14px;
        }

        .logout-btn:hover {
            background: #5568d3;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
        }

        .stats {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }

        .stat-card {
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
            text-align: center;
        }

        .stat-card h3 {
            color: #667eea;
            font-size: 32px;
            margin-bottom: 10px;
        }

        .stat-card p {
            color: #666;
            font-size: 14px;
        }

        .actions {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
            flex-wrap: wrap;
        }

        .actions a,
        .actions button {
            padding: 10px 20px;
            background: white;
            color: #667eea;
            border: 2px solid #667eea;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
            font-weight: 600;
            transition: all 0.3s;
        }

        .actions a:hover,
        .actions button:hover {
            background: #667eea;
            color: white;
        }

        .todos-section {
            background: white;
            border-radius: 10px;
            padding: 20px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
        }

        .todos-section h2 {
            color: #333;
            margin-bottom: 20px;
            border-bottom: 2px solid #667eea;
            padding-bottom: 10px;
        }

        .todo-item {
            border: 1px solid #ddd;
            padding: 15px;
            margin-bottom: 10px;
            border-radius: 5px;
            background: #f9f9f9;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .todo-item.completed {
            opacity: 0.7;
            background: #f0f0f0;
        }

        .todo-content {
            flex: 1;
        }

        .todo-title {
            font-size: 18px;
            font-weight: 600;
            color: #333;
            margin-bottom: 5px;
        }

        .todo-item.completed .todo-title {
            text-decoration: line-through;
            color: #999;
        }

        .todo-meta {
            display: flex;
            gap: 15px;
            font-size: 12px;
            color: #999;
        }

        .priority-high {
            color: #d9534f;
        }

        .priority-medium {
            color: #f0ad4e;
        }

        .priority-low {
            color: #5cb85c;
        }

        .todo-actions {
            display: flex;
            gap: 10px;
        }

        .todo-actions a,
        .todo-actions button {
            padding: 6px 12px;
            border: none;
            border-radius: 3px;
            cursor: pointer;
            font-size: 12px;
            text-decoration: none;
        }

        .edit-btn {
            background: #5cb85c;
            color: white;
        }

        .delete-btn {
            background: #d9534f;
            color: white;
        }

        .xml-btn {
            background: #5bc0de;
            color: white;
        }

        .empty-message {
            text-align: center;
            color: #999;
            padding: 40px 20px;
        }

        .filter-buttons {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
            flex-wrap: wrap;
        }

        .filter-buttons a {
            padding: 8px 16px;
            background: #e9ecef;
            color: #333;
            border: none;
            border-radius: 5px;
            text-decoration: none;
            cursor: pointer;
            font-size: 14px;
        }

        .filter-buttons a.active {
            background: #667eea;
            color: white;
        }

        .filter-buttons a:hover {
            background: #667eea;
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <div>
                <h1>TodoList Manager</h1>
            </div>
            <div class="user-info">
                <span>Welcome, <strong>${user.fullName}</strong></span>
                <a href="/logout" class="logout-btn">Logout</a>
            </div>
        </div>

        <div class="stats">
            <div class="stat-card">
                <h3>${totalCount}</h3>
                <p>Total Todos</p>
            </div>
            <div class="stat-card">
                <h3>${completedCount}</h3>
                <p>Completed</p>
            </div>
            <div class="stat-card">
                <h3>${totalCount - completedCount}</h3>
                <p>Remaining</p>
            </div>
        </div>

        <div class="actions">
            <a href="/todo/add">➕ Add New Todo</a>
            <a href="/todo/xml-all">📄 Export All as XML</a>
        </div>

        <div class="filter-buttons">
            <a href="/dashboard">All</a>
            <a href="/todo/filter?filter=incomplete">Incomplete</a>
            <a href="/todo/filter?filter=completed">Completed</a>
            <a href="/todo/filter?filter=high">High Priority</a>
            <a href="/todo/filter?filter=medium">Medium Priority</a>
            <a href="/todo/filter?filter=low">Low Priority</a>
        </div>

        <div class="todos-section">
            <h2>Your Todos</h2>
            <c:if test="${empty todos}">
                <div class="empty-message">
                    <p>No todos found. <a href="/todo/add">Create your first todo!</a></p>
                </div>
            </c:if>
            <c:forEach var="todo" items="${todos}">
                <div class="todo-item ${todo.isCompleted ? 'completed' : ''}">
                    <div class="todo-content">
                        <div class="todo-title">${todo.title}</div>
                        <div class="todo-meta">
                            <span>Created: ${todo.createdAtFormatted}</span>
                            <c:if test="${not empty todo.dueDate}">
                                <span>Due: ${todo.dueDateFormatted}</span>
                            </c:if>
                            <span class="priority-${todo.priority.name().toLowerCase()}">Priority: ${todo.priority}</span>
                        </div>
                    </div>
                    <div class="todo-actions">
                        <a href="/todo/edit/${todo.id}" class="edit-btn">Edit</a>
                        <a href="/todo/delete/${todo.id}" class="delete-btn" onclick="return confirm('Are you sure?')">Delete</a>
                        <a href="/todo/xml/${todo.id}" class="xml-btn">XML</a>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</body>
</html>
