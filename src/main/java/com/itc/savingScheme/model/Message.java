package com.itc.savingScheme.model;

/**
 * Message is a model class that represents a message in the chat system.
 * It contains fields for the role of the sender (e.g., user or assistant)
 * and the content of the message.
 */
public class Message {

    private String role;
    private String content;

    public Message(String role, String content) {
        this.role = role;
        this.content = content;
    }

    public String getRole() {
        return role;
    }

    public String getContent() {
        return content;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
