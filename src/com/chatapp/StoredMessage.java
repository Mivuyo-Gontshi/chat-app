package com.chatapp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class StoredMessage {
    public String messageId;
    public int numSent;
    public String sender;
    public String receiver;
    public String content;
    public String hash;
    public String timestamp;

    @JsonCreator
    public StoredMessage(@JsonProperty("messageId") String messageId,
                         @JsonProperty("numSent") int numSent,
                         @JsonProperty("sender") String sender,
                         @JsonProperty("receiver") String receiver,
                         @JsonProperty("content") String content,
                         @JsonProperty("hash") String hash,
                         @JsonProperty("timestamp") String timestamp) {
        this.messageId = messageId;
        this.numSent = numSent;
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.hash = hash;
        this.timestamp = timestamp;
    }
}
