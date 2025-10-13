package com.chatapp;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Message implements Serializable {
    private static final long serialVersionUID = 1L;
    public enum Status { SENT, DELIVERED, READ }
    private String sender;
    private String receiver;
    private String content;
    private LocalDateTime timestamp;
    private Status status;

    public Message(String sender, String receiver, String content) {
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.timestamp = LocalDateTime.now();
        this.status = Status.SENT;
    }

    public String getSender() { return sender; }
    public String getReceiver() { return receiver; }
    public String getContent() { return content; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }

    public String getTickSymbol() {
        switch (status) {
            case SENT: return "\u2713"; // ✓
            case DELIVERED: return "\u2713\u2713"; // ✓✓
            case READ: return "<html><font color='blue'>\u2713\u2713</font></html>"; // blue ✓✓
            default: return "";
        }
    }

    @Override
    public String toString() {
        return "[" + getFormattedTimestamp() + "] " + sender + " to " + receiver + ": " + content;
    }
}
