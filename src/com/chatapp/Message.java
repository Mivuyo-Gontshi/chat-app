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
    private String messageId; // 10-digit unique id
    private int numSent; // sequential number of message
    private static int counter = 0; // increments for each message created

    public Message(String sender, String receiver, String content) {
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.timestamp = LocalDateTime.now();
        this.status = Status.SENT;
        this.messageId = generateMessageId();
        this.numSent = ++counter;
    }

    private String generateMessageId() {
        java.util.Random rnd = new java.util.Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) sb.append(rnd.nextInt(10));
        return sb.toString();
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

    // Assignment methods
    public boolean checkMessageID() {
        return messageId != null && messageId.length() <= 10;
    }

    public boolean checkRecipientCell() {
        if (receiver == null) return false;
        String r = receiver.trim();
        if (r.startsWith("+")) {
            // international number: allow between 8 and 15 chars (digits + plus)
            return r.length() >= 8 && r.length() <= 15 && r.substring(1).chars().allMatch(Character::isDigit);
        } else {
            // local number: allow up to 10 digits
            return r.length() <= 10 && r.chars().allMatch(Character::isDigit);
        }
    }

    public String createMessageHash() {
        String idPart = (messageId != null && messageId.length() >= 2) ? messageId.substring(0, 2) : "00";
        String numberPart = String.valueOf(numSent);
        // first and last words
        String[] words = content.trim().split("\\s+");
        String first = words.length > 0 ? words[0].replaceAll("[^A-Za-z0-9]", "") : "";
        String last = words.length > 1 ? words[words.length - 1].replaceAll("[^A-Za-z0-9]", "") : first;
        String combined = (first + last).toUpperCase();
        return idPart + ":" + numberPart + ":" + combined;
    }

    public String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"messageId\":\"").append(messageId).append("\",");
        sb.append("\"numSent\":").append(numSent).append(",");
        sb.append("\"sender\":\"").append(escapeJson(sender)).append("\",");
        sb.append("\"receiver\":\"").append(escapeJson(receiver)).append("\",");
        sb.append("\"content\":\"").append(escapeJson(content)).append("\",");
        sb.append("\"hash\":\"").append(createMessageHash()).append("\",");
        sb.append("\"timestamp\":\"").append(getFormattedTimestamp()).append("\"");
        sb.append("}");
        return sb.toString();
    }

    // Helpers for external managers/tests
    public String getMessageId() { return messageId; }
    public int getNumSent() { return numSent; }
    // For compatibility where other code expects a generator-like id
    public String generateMessageIdForReport() { return messageId; }
    public int getNumSentForReport() { return numSent; }

    private String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }

    public String printMessageDetails() {
        return "MessageID: " + messageId + "\n" +
               "Message Hash: " + createMessageHash() + "\n" +
               "Recipient: " + receiver + "\n" +
               "Message: " + content;
    }

    public static int returnTotalMessages() { return counter; }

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
