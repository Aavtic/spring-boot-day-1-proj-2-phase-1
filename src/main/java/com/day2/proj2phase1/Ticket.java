package com.day2.proj2phase1;

public class Ticket {
    private int ticketId;
    private String title;
    private String description;
    private String status;
    private User user;

    Ticket(int ticketId, String title, String description, String status, User user) {
        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.user = user;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void displayDetails() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
        System.out.println("User: \n");
        user.displayDetails();
    }
}