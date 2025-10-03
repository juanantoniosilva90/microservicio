package com.example.demo.model;

public class Message {

    private String content;
    private String author;

    // Constructor vacío requerido por Spring
    public Message() {
    }

    public Message(String content, String author) {
        this.content = content;
        this.author = author;
    }

    // Getters y Setters
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
