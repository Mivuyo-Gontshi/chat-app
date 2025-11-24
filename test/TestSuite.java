import com.chatapp.ChatManager;
import com.chatapp.StoredMessage;
import com.chatapp.Message;

public class TestSuite {
    private static void assertEquals(String testName, Object expected, Object actual) {
        if (expected == null && actual == null) {
            System.out.println("PASS: " + testName);
            return;
        }
        if (expected != null && expected.equals(actual)) {
            System.out.println("PASS: " + testName);
        } else {
            System.err.println("FAIL: " + testName + " -- expected: " + expected + " but got: " + actual);
            System.exit(2);
        }
    }

    public static void main(String[] args) {
        ChatManager cm = new ChatManager();
        cm.populateTestData();

        // Test 1: Sent Messages array correctly populated
        boolean has1 = false, has4 = false;
        for (Message m : cm.sentMessages) {
            if (m.getContent().equals("Did you get the cake?")) has1 = true;
            if (m.getContent().equals("It is dinner time !")) has4 = true;
        }
        assertEquals("Sent messages contain message1", true, has1);
        assertEquals("Sent messages contain message4", true, has4);

        // Test 2: Display the longest message across messages 1-4
        String expectedLongest = "Where are you? You are late! I have asked you to be on time.";
        assertEquals("Longest message across all", expectedLongest, cm.getLongestMessageAcrossAll());

        // Test 3: Search for message by recipient (0838884567)
        java.util.List<String> found4 = cm.findAllMessagesToRecipient("0838884567");
        assertEquals("Search by recipient 0838884567 returns message4", "It is dinner time !", found4.size() > 0 ? found4.get(0) : null);

        // Test 4: Search all messages for recipient +27838884567
        java.util.List<String> foundB = cm.findAllMessagesToRecipient("+27838884567");
        assertEquals("Messages to +27838884567 count", 2, foundB.size());

        // Test 5: Delete a message using message hash (Test Message 2)
        String hashToDelete = cm.storedMessages.get(0).hash;
        boolean deleted = cm.deleteByHash(hashToDelete);
        assertEquals("Delete stored message by hash returns true", true, deleted);
        java.util.List<String> afterDelete = cm.findAllMessagesToRecipient("+27838884567");
        assertEquals("Messages to +27838884567 after deletion count", 1, afterDelete.size());

        // Test 6: Display report contains sent messages
        String report = cm.getSentReport();
        assertEquals("Report contains Did you get the cake?", true, report.contains("Did you get the cake?"));
        assertEquals("Report contains It is dinner time !", true, report.contains("It is dinner time !"));

        System.out.println("All tests passed.");
    }
}
