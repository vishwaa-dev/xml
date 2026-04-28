package com.todolist.repository;

import com.todolist.entity.TodoItem;
import com.todolist.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TodoItemRepository extends JpaRepository<TodoItem, Long> {
    List<TodoItem> findByUserOrderByCreatedAtDesc(User user);
    List<TodoItem> findByUserAndIsCompletedOrderByCreatedAtDesc(User user, Boolean isCompleted);
    List<TodoItem> findByUserAndPriorityOrderByCreatedAtDesc(User user, TodoItem.Priority priority);
    
    @Query("SELECT t FROM TodoItem t WHERE t.user = :user AND t.dueDate BETWEEN :startDate AND :endDate ORDER BY t.dueDate ASC")
    List<TodoItem> findByUserAndDueDateRange(@Param("user") User user, 
                                              @Param("startDate") LocalDateTime startDate, 
                                              @Param("endDate") LocalDateTime endDate);
    
    long countByUser(User user);

    long countByUserAndIsCompleted(User user, Boolean isCompleted);
}
