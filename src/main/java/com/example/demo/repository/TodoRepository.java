package com.example.demo.repository;

import com.example.demo.model.Todo;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TodoRepository extends JpaRepository<Todo, UUID> {
    List<Todo> findByUserId(UUID id);
    List<Todo> findByUser(User user);
}
