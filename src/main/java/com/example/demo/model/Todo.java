package com.example.demo.model;


import jakarta.persistence.*;

import java.util.UUID;
@Entity
@Table(name = "todos")
public class Todo {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String text;

    private boolean completed = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    protected Todo() {}

    public Todo(UUID id, String text, boolean completed,  User user) {
        this.text = text;
        this.completed = completed;
        this.id = id;
        this.user = user;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        System.out.println("setCompleted "  + completed);
        this.completed = completed;
    }

    public void toggle() {
        System.out.println("toggle "  + !this.completed);
        this.completed = !this.completed;
    }

    public User getUser() {
        return user;
    }

}
