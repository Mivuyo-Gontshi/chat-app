package com.chatapp;

import java.util.*;
import java.io.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.SequenceWriter;

public class ChatManager {
    public final List<Message> sentMessages = new ArrayList<>();
    public final List<Message> disregardedMessages = new ArrayList<>();
    public final List<StoredMessage> storedMessages = new ArrayList<>();
    public final List<String> messageHashes = new ArrayList<>();
    public final List<String> messageIds = new ArrayList<>();

    private final String storedFile = "stored_messages.jsonl";
    private final ObjectMapper mapper = new ObjectMapper();

    public ChatManager() {
        loadStoredMessagesFromFile();
    }

    public void loadStoredMessagesFromFile() {
        storedMessages.clear();
        File f = new File(storedFile);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                StoredMessage sm = mapper.readValue(line, StoredMessage.class);
                if (sm != null) storedMessages.add(sm);
            }
        } catch (IOException e) {
            System.err.println("Failed to read stored messages: " + e.getMessage());
        }
    }

    public void appendStoredMessage(StoredMessage sm) {
        storedMessages.add(sm);
        try (FileWriter fw = new FileWriter(storedFile, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            String line = mapper.writeValueAsString(sm);
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Failed to append stored message: " + e.getMessage());
        }
    }

    public void collectHashesAndIds() {
        messageHashes.clear();
        messageIds.clear();
        for (Message m : sentMessages) {
            messageHashes.add(m.createMessageHash());
            messageIds.add(m.getReceiver().equals("") ? "" : m.getReceiver());
            messageIds.add(m.generateMessageIdForReport());
        }
        for (Message m : disregardedMessages) messageHashes.add(m.createMessageHash());
        for (StoredMessage sm : storedMessages) {
            if (sm.hash != null && !sm.hash.isEmpty()) messageHashes.add(sm.hash);
            if (sm.messageId != null && !sm.messageId.isEmpty()) messageIds.add(sm.messageId);
        }
    }

    // For tests: populate arrays with the test data specified in the assignment
    public void populateTestData() {
        // Clear existing
        sentMessages.clear();
        disregardedMessages.clear();
        storedMessages.clear();
        messageHashes.clear();
        messageIds.clear();

        // Message 1: Sent
        Message m1 = new Message("Developer", "+27834557896", "Did you get the cake?");
        sentMessages.add(m1);

        // Message 2: Stored
        Message tmp2 = new Message("Developer", "+27838884567", "Where are you? You are late! I have asked you to be on time.");
        StoredMessage sm2 = new StoredMessage(tmp2.generateMessageIdForReport(), tmp2.getNumSentForReport(), tmp2.getSender(), tmp2.getReceiver(), tmp2.getContent(), tmp2.createMessageHash(), tmp2.getFormattedTimestamp());
        storedMessages.add(sm2);
        // simulate writing to file

        // Message 3: Disregard
        Message m3 = new Message("Developer", "+27834484567", "Yohoooo, I am at your gate.");
        disregardedMessages.add(m3);

        // Message 4: Sent (local number)
        Message m4 = new Message("Developer", "0838884567", "It is dinner time !");
        sentMessages.add(m4);

        // Message 5: Stored
        Message tmp5 = new Message("Developer", "+27838884567", "Ok, I am leaving without you.");
        StoredMessage sm5 = new StoredMessage(tmp5.generateMessageIdForReport(), tmp5.getNumSentForReport(), tmp5.getSender(), tmp5.getReceiver(), tmp5.getContent(), tmp5.createMessageHash(), tmp5.getFormattedTimestamp());
        storedMessages.add(sm5);

        // fill messageHashes and messageIds
        for (Message m : sentMessages) {
            messageHashes.add(m.createMessageHash());
            messageIds.add(m.generateMessageIdForReport());
        }
        for (StoredMessage sm : storedMessages) {
            if (sm.hash != null && !sm.hash.isEmpty()) messageHashes.add(sm.hash);
            if (sm.messageId != null && !sm.messageId.isEmpty()) messageIds.add(sm.messageId);
        }
    }

    public String getLongestMessageAcrossAll() {
        String best = "";
        for (Message m : sentMessages) if (m.getContent().length() > best.length()) best = m.getContent();
        for (Message m : disregardedMessages) if (m.getContent().length() > best.length()) best = m.getContent();
        for (StoredMessage sm : storedMessages) if (sm.content != null && sm.content.length() > best.length()) best = sm.content;
        return best;
    }

    public List<String> getSenderRecipientPairs() {
        List<String> out = new ArrayList<>();
        for (Message m : sentMessages) out.add(m.getSender() + " -> " + m.getReceiver());
        return out;
    }

    public String getLongestSentMessage() {
        String best = "";
        for (Message m : sentMessages) {
            if (m.getContent().length() > best.length()) best = m.getContent();
        }
        return best;
    }

    public Message findByMessageId(String id) {
        for (Message m : sentMessages) if (m.generateMessageIdForReport().equals(id)) return m;
        for (StoredMessage sm : storedMessages) if (sm.messageId.equals(id)) return new Message(sm.sender, sm.receiver, sm.content);
        return null;
    }

    public List<String> findAllMessagesToRecipient(String recipient) {
        List<String> out = new ArrayList<>();
        for (Message m : sentMessages) if (m.getReceiver().equals(recipient)) out.add(m.getContent());
        for (StoredMessage sm : storedMessages) if (sm.receiver.equals(recipient)) out.add(sm.content);
        return out;
    }

    public boolean deleteByHash(String hash) {
        Iterator<StoredMessage> it = storedMessages.iterator();
        boolean removed = false;
        while (it.hasNext()) {
            StoredMessage sm = it.next();
            if (sm.hash.equals(hash)) { it.remove(); removed = true; }
        }
        if (removed) saveStoredMessagesToFile();
        return removed;
    }

    public void saveStoredMessagesToFile() {
        try (FileWriter fw = new FileWriter(storedFile, false);
             BufferedWriter bw = new BufferedWriter(fw)) {
            for (StoredMessage sm : storedMessages) {
                String line = mapper.writeValueAsString(sm);
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Failed to save stored messages: " + e.getMessage());
        }
    }

    public String getSentReport() {
        StringBuilder sb = new StringBuilder();
        for (Message m : sentMessages) {
            sb.append("Hash: ").append(m.createMessageHash()).append(" | Recipient: ").append(m.getReceiver()).append(" | Message: ").append(m.getContent()).append("\n");
        }
        return sb.toString();
    }
}
