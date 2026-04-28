package com.todolist.controller;

import com.todolist.entity.User;
import com.todolist.service.TodoItemService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private TodoItemService todoItemService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("todos", todoItemService.getTodoItemsByUser(user));
        model.addAttribute("completedCount", todoItemService.getCompletedCount(user));
        model.addAttribute("totalCount", todoItemService.getTotalCount(user));
        model.addAttribute("user", user);

        return "dashboard";
    }
}
