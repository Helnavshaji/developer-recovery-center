package model;

import java.time.LocalDate;

public class Task {

    private int id;
    private String title;
    private String description;
    private boolean completed;
    private int developerId;
    private LocalDate dueDate;

    public Task(int id, String title, String description, int developerId, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.developerId = developerId;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getDeveloperId() {
        return developerId;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", developerId=" + developerId +
                ", dueDate=" + dueDate +
                ", completed=" + completed +
                '}';
    }
}