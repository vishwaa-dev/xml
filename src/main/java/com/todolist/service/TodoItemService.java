package com.todolist.service;

import com.todolist.entity.TodoItem;
import com.todolist.entity.User;
import com.todolist.repository.TodoItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TodoItemService {
    
    @Autowired
    private TodoItemRepository todoItemRepository;

    public TodoItem createTodoItem(String title, String description, TodoItem.Priority priority, 
                                   LocalDateTime dueDate, User user) {
        TodoItem todoItem = new TodoItem();
        todoItem.setTitle(title);
        todoItem.setDescription(description);
        todoItem.setPriority(priority);
        todoItem.setDueDate(dueDate);
        todoItem.setUser(user);
        todoItem.setIsCompleted(false);
        return todoItemRepository.save(todoItem);
    }

    public List<TodoItem> getTodoItemsByUser(User user) {
        return todoItemRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public List<TodoItem> getCompletedTodos(User user) {
        return todoItemRepository.findByUserAndIsCompletedOrderByCreatedAtDesc(user, true);
    }

    public List<TodoItem> getIncompleteTodos(User user) {
        return todoItemRepository.findByUserAndIsCompletedOrderByCreatedAtDesc(user, false);
    }

    public List<TodoItem> getTodosByPriority(User user, TodoItem.Priority priority) {
        return todoItemRepository.findByUserAndPriorityOrderByCreatedAtDesc(user, priority);
    }

    public List<TodoItem> getTodosByDateRange(User user, LocalDateTime startDate, LocalDateTime endDate) {
        return todoItemRepository.findByUserAndDueDateRange(user, startDate, endDate);
    }

    public Optional<TodoItem> getTodoById(Long id) {
        return todoItemRepository.findById(id);
    }

    public TodoItem updateTodoItem(TodoItem todoItem) {
        return todoItemRepository.save(todoItem);
    }

    public void deleteTodoItem(Long id) {
        todoItemRepository.deleteById(id);
    }

    public long getCompletedCount(User user) {
        return todoItemRepository.countByUserAndIsCompleted(user, true);
    }

    public long getTotalCount(User user) {
        return todoItemRepository.findByUserOrderByCreatedAtDesc(user).size();
    }
}
