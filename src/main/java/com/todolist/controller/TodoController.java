package com.todolist.controller;

import com.todolist.entity.TodoItem;
import com.todolist.entity.User;
import com.todolist.service.TodoItemService;
import com.todolist.util.TodoXMLConverter;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/todo")
public class TodoController {

    @Autowired
    private TodoItemService todoItemService;

    private User getLoggedInUser(HttpSession session) {
        return (User) session.getAttribute("loggedInUser");
    }

    @GetMapping("/add")
    public String showAddTodoPage(HttpSession session) {
        User user = getLoggedInUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        return "add-todo";
    }

    @PostMapping("/add")
    public String addTodo(@RequestParam String title, 
                          @RequestParam(required = false) String description,
                          @RequestParam String priority,
                          @RequestParam(required = false) String dueDate,
                          HttpSession session, 
                          Model model) {
        User user = getLoggedInUser(session);
        if (user == null) {
            return "redirect:/login";
        }

        try {
            LocalDateTime dueDatetime = null;
            if (dueDate != null && !dueDate.isEmpty()) {
                dueDatetime = LocalDateTime.parse(dueDate, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            }

            todoItemService.createTodoItem(title, description, 
                    TodoItem.Priority.valueOf(priority.toUpperCase()), dueDatetime, user);
            
            return "redirect:/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add todo: " + e.getMessage());
            return "add-todo";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditTodoPage(@PathVariable Long id, HttpSession session, Model model) {
        User user = getLoggedInUser(session);
        if (user == null) {
            return "redirect:/login";
        }

        Optional<TodoItem> todo = todoItemService.getTodoById(id);
        if (todo.isPresent() && todo.get().getUser().getId().equals(user.getId())) {
            model.addAttribute("todo", todo.get());
            return "edit-todo";
        }
        return "redirect:/dashboard";
    }

    @PostMapping("/edit/{id}")
    public String editTodo(@PathVariable Long id,
                           @RequestParam String title,
                           @RequestParam(required = false) String description,
                           @RequestParam String priority,
                           @RequestParam(required = false) String dueDate,
                           @RequestParam(required = false, defaultValue = "false") Boolean completed,
                           HttpSession session) {
        User user = getLoggedInUser(session);
        if (user == null) {
            return "redirect:/login";
        }

        Optional<TodoItem> todoOpt = todoItemService.getTodoById(id);
        if (todoOpt.isPresent() && todoOpt.get().getUser().getId().equals(user.getId())) {
            TodoItem todo = todoOpt.get();
            todo.setTitle(title);
            todo.setDescription(description);
            todo.setPriority(TodoItem.Priority.valueOf(priority.toUpperCase()));
            todo.setIsCompleted(completed);
            
            if (dueDate != null && !dueDate.isEmpty()) {
                todo.setDueDate(LocalDateTime.parse(dueDate, DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            }

            todoItemService.updateTodoItem(todo);
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id, HttpSession session) {
        User user = getLoggedInUser(session);
        if (user == null) {
            return "redirect:/login";
        }

        Optional<TodoItem> todo = todoItemService.getTodoById(id);
        if (todo.isPresent() && todo.get().getUser().getId().equals(user.getId())) {
            todoItemService.deleteTodoItem(id);
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/filter")
    public String filterTodos(@RequestParam(defaultValue = "all") String filter,
                              HttpSession session, 
                              Model model) {
        User user = getLoggedInUser(session);
        if (user == null) {
            return "redirect:/login";
        }

        List<TodoItem> todos;
        if ("completed".equals(filter)) {
            todos = todoItemService.getCompletedTodos(user);
        } else if ("incomplete".equals(filter)) {
            todos = todoItemService.getIncompleteTodos(user);
        } else if ("high".equals(filter)) {
            todos = todoItemService.getTodosByPriority(user, TodoItem.Priority.HIGH);
        } else if ("medium".equals(filter)) {
            todos = todoItemService.getTodosByPriority(user, TodoItem.Priority.MEDIUM);
        } else if ("low".equals(filter)) {
            todos = todoItemService.getTodosByPriority(user, TodoItem.Priority.LOW);
        } else {
            todos = todoItemService.getTodoItemsByUser(user);
        }

        model.addAttribute("todos", todos);
        model.addAttribute("user", user);
        model.addAttribute("filter", filter);
        return "dashboard";
    }

    @GetMapping("/xml/{id}")
    @ResponseBody
    public ResponseEntity<String> getTodoAsXML(@PathVariable Long id, HttpSession session) {
        User user = getLoggedInUser(session);
        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        Optional<TodoItem> todo = todoItemService.getTodoById(id);
        if (todo.isPresent() && todo.get().getUser().getId().equals(user.getId())) {
            try {
                String xmlString = TodoXMLConverter.todoToXMLString(todo.get());
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_XML)
                        .body(xmlString);
            } catch (Exception e) {
                return ResponseEntity.status(500).body("Error converting to XML");
            }
        }
        return ResponseEntity.status(404).build();
    }

    @GetMapping("/xml-all")
    @ResponseBody
    public ResponseEntity<String> getAllTodosAsXML(HttpSession session) {
        User user = getLoggedInUser(session);
        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        try {
            List<TodoItem> todos = todoItemService.getTodoItemsByUser(user);
            String xmlString = TodoXMLConverter.todosToXMLString(todos);
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_XML)
                    .body(xmlString);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error converting to XML");
        }
    }
}
