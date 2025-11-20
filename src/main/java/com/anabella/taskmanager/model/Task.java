package com.anabella.taskmanager.model;

import java.time.LocalDate;
import java.util.UUID;

public class Task {
    public enum Status { PENDING, DONE }

    private String id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private Status status;

    public Task() {}

    public Task(String title, String description, LocalDate dueDate) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = Status.PENDING;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - vence: %s",
                id, title, status, dueDate == null ? "sin fecha" : dueDate.toString());
    }
}
