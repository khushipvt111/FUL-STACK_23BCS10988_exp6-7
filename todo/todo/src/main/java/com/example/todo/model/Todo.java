package com.example.todo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "todos")
public class Todo {

    @Id
    private Integer id; // integer ID

    private String title;
    private boolean status;

    public Todo() {}

    public Todo(Integer id, String title, boolean status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}