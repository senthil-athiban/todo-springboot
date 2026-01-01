package com.example.demo.controller;

import com.example.demo.dto.CreateTodoRequest;
import com.example.demo.dto.TodoResponse;
import com.example.demo.model.Todo;
import com.example.demo.model.User;
import com.example.demo.service.TodoService;
import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/todo")
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping
    public List<TodoResponse> getTodos(Authentication auth) {
        User user = (User) auth.getPrincipal();
        List<TodoResponse> todos = service.getTodos(user);
        System.out.println("========== todos: " + todos);
        return todos;
    }

    @PostMapping
    public Todo createTodo(@Valid @RequestBody CreateTodoRequest request, Authentication auth) {
        User user = (User) auth.getPrincipal();
        System.out.println("user " + user);
        return service.createTodo(request.getTitle(), user);
    }

    @PutMapping("{id}/toggle")
    public void toggleTodo(@PathVariable UUID id) {
        System.out.println("=============Reaching=============" + id);
        service.toggleTodo(id);
    }

    @GetMapping("/heartbeat")
    public String heartbeat() {
        return "OK";
    }
}
