package model;

import enums.Priority;
import enums.Status;

public class Task {
    int id;
    public String title;
    String description;
    public Priority priority;
    public Status status;
    public String assignee;

    public Task(int id, String title, Priority priority, Status status, String assignee) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.assignee = assignee;
    }
    public int getId() {
        return id;
    }

    public Status getStatus(){
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
    public String gettitle(){
        return title;
    }
    public String getAssignee(){
        return assignee;
    }
    public Priority getPriority(){
        return priority;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", priority=" + priority +
                ", status=" + status +
                ", assignee='" + assignee + '\'' +
                '}';
    }
}
