package com.chatapp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class ChatManagerTest {

    private ChatManager cm;

    @BeforeEach
    public void setup() {
        cm = new ChatManager();
        // ensure clean
        cm.storedMessages.clear();
        cm.sentMessages.clear();
        cm.disregardedMessages.clear();
        cm.messageHashes.clear();
        cm.messageIds.clear();
        cm.populateTestData();
    }

    @Test
    public void testSentMessagesPopulated() {
        boolean found1 = false, found4 = false;
        for (Message m : cm.sentMessages) {
            if ("Did you get the cake?".equals(m.getContent())) found1 = true;
            if ("It is dinner time !".equals(m.getContent())) found4 = true;
        }
        assertTrue(found1, "Should contain message 1");
        assertTrue(found4, "Should contain message 4");
    }

    @Test
    public void testLongestMessage() {
        String expected = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expected, cm.getLongestMessageAcrossAll());
    }

    @Test
    public void testSearchByRecipient() {
        List<String> found = cm.findAllMessagesToRecipient("0838884567");
        assertFalse(found.isEmpty());
        assertEquals("It is dinner time !", found.get(0));
    }

    @Test
    public void testSearchAllMessagesForRecipient() {
        List<String> found = cm.findAllMessagesToRecipient("+27838884567");
        assertEquals(2, found.size());
    }

    @Test
    public void testDeleteByHash() {
        assertFalse(cm.storedMessages.isEmpty());
        String hash = cm.storedMessages.get(0).hash;
        boolean deleted = cm.deleteByHash(hash);
        assertTrue(deleted);
    }

    @Test
    public void testReportContainsSent() {
        String report = cm.getSentReport();
        assertTrue(report.contains("Did you get the cake?"));
        assertTrue(report.contains("It is dinner time !"));
    }
}
