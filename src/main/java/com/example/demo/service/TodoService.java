package com.example.demo.service;

import com.example.demo.dto.TodoResponse;
import com.example.demo.model.Todo;
import com.example.demo.model.User;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.example.demo.repository.TodoRepository;
import java.util.List;
import java.util.UUID;

@Service
public class TodoService {
    private static final Logger log = LoggerFactory.getLogger(TodoService.class);
    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }


    public List<TodoResponse> getTodos(User user) {
        return repository.findByUser(user).stream().map(todo -> new TodoResponse(todo.getId(), todo.getText(), todo.isCompleted())).toList();
    }

    public Todo createTodo(String title, User user) {
        Todo todo = new Todo(UUID.randomUUID(), title, false, user);
        return repository.save(todo);
    }

    @Transactional
    public void toggleTodo(UUID id) {
        Todo todo = repository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
        System.out.println("todo:" + todo);
        System.out.println("is completed" + todo.isCompleted());
//        todo.setCompleted(!todo.isCompleted());
        todo.toggle();
    }

}
