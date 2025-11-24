package com.chatapp;

import java.util.*;
import java.io.*;

public class Main {
    private static final String STORED_JSON = "stored_messages.jsonl";

    public static void main(String[] args) {
        runConsoleApp();
    }

    private static void appendJsonLine(String json) {
        try (FileWriter fw = new FileWriter(STORED_JSON, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(json);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Failed to write stored message: " + e.getMessage());
        }
    }

    private static void runConsoleApp() {
    Scanner scanner = new Scanner(System.in);
    Login login = new Login();
    ChatManager cm = new ChatManager();

        System.out.println("Welcome to QuickChat.");

        // require login
        boolean loggedIn = false;
        String username = null;
        while (!loggedIn) {
            System.out.print("Enter username: ");
            String u = scanner.nextLine().trim();
            System.out.print("Enter password: ");
            String p = scanner.nextLine();
            if (login.loginUser(u, p)) {
                loggedIn = true;
                username = u;
                System.out.println("Login successful. Welcome, " + u + "!");
            } else {
                System.out.println("Login failed. Please try again.");
                System.out.print("Register new user? (y/N): ");
                String r = scanner.nextLine().trim().toLowerCase();
                if (r.equals("y")) {
                    System.out.print("New username: ");
                    String nu = scanner.nextLine().trim();
                    System.out.print("New password: ");
                    String np = scanner.nextLine();
                    System.out.print("Cellphone: ");
                    String nc = scanner.nextLine().trim();
                    String res = login.registerUser(nu, np, nc, "", "");
                    System.out.println(res);
                }
            }
        }

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("Menu:");
            System.out.println("1) Send Messages");
            System.out.println("2) Array Operations (populate/search/report/delete)");
            System.out.println("3) Show recently sent messages - Coming Soon");
            System.out.println("4) Quit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("How many messages do you want to send? ");
                    int num = 0;
                    try {
                        num = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number.");
                        break;
                    }
                    for (int i = 1; i <= num; i++) {
                        System.out.println("--- Message " + i + " of " + num + " ---");
                        System.out.print("Recipient (cell number): ");
                        String rec = scanner.nextLine().trim();
                        System.out.print("Message (max 250 chars): ");
                        String text = scanner.nextLine();
                        if (text.length() > 250) {
                            int extra = text.length() - 250;
                            System.out.println("Message exceeds 250 characters by " + extra + ", please reduce size.");
                            i--; // retry this message
                            continue;
                        }
                        Message m = new Message(username, rec, text);

                        // Validate recipient
                        if (!m.checkRecipientCell()) {
                            System.out.println("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
                            i--; // retry
                            continue;
                        }

                        // After constructing message, offer send/store/disregard
                        System.out.println("Choose: 1) Send Message  2) Disregard Message  3) Store Message to send later");
                        System.out.print("Option: ");
                        String opt = scanner.nextLine().trim();
                                        if (opt.equals("1")) {
                                        cm.sentMessages.add(m);
                            System.out.println("Message successfully sent.");
                            // Show details
                            try {
                                javax.swing.JOptionPane.showMessageDialog(null, m.printMessageDetails());
                            } catch (Exception ex) {
                                // headless or no GUI available - fall back to console
                                System.out.println(m.printMessageDetails());
                            }
                        } else if (opt.equals("2")) {
                            System.out.println("Disregarded. Press 0 to delete message.");
                        } else if (opt.equals("3")) {
                            appendJsonLine(m.toJson());
                            System.out.println("Message successfully stored.");
                        } else {
                            System.out.println("Invalid option - message disregarded.");
                        }
                    }
                    System.out.println("Total messages sent this session: " + cm.sentMessages.size());
                    break;
                case "2":
                    boolean subRunning = true;
                    while (subRunning) {
                        System.out.println("\nArray Operations Menu:");
                        System.out.println("a) Populate arrays with provided test data");
                        System.out.println("b) Display sender and recipient of all sent messages");
                        System.out.println("c) Display the longest sent message");
                        System.out.println("d) Search for a message ID");
                        System.out.println("e) Search for all messages sent to a recipient");
                        System.out.println("f) Delete a message using message hash");
                        System.out.println("g) Display report of all sent messages");
                        System.out.println("h) List stored messages (id/hash/recipient/content)");
                        System.out.println("i) List disregarded messages");
                        System.out.println("j) List message hashes and message IDs");
                        System.out.println("k) Save stored messages to file");
                        System.out.println("q) Back to main menu");
                        System.out.print("Choose option (a-k or q): ");
                        String sub = scanner.nextLine().trim().toLowerCase();
                        switch (sub) {
                            case "a":
                                cm.populateTestData();
                                System.out.println("Test data populated into arrays.");
                                break;
                            case "b":
                                for (String s : cm.getSenderRecipientPairs()) System.out.println(s);
                                break;
                            case "c":
                                System.out.println("Longest message across all arrays: \n" + cm.getLongestMessageAcrossAll());
                                break;
                            case "d":
                                System.out.print("Enter message ID to search: ");
                                String id = scanner.nextLine().trim();
                                Message found = cm.findByMessageId(id);
                                if (found != null) System.out.println("Found: recipient=" + found.getReceiver() + " message=\"" + found.getContent() + "\"");
                                else System.out.println("Message ID not found.");
                                break;
                            case "e":
                                System.out.print("Enter recipient to search (full number): ");
                                String r = scanner.nextLine().trim();
                                for (String msg : cm.findAllMessagesToRecipient(r)) System.out.println(msg);
                                break;
                            case "f":
                                System.out.print("Enter message hash to delete: ");
                                String h = scanner.nextLine().trim();
                                boolean ok = cm.deleteByHash(h);
                                if (ok) System.out.println("Message successfully deleted."); else System.out.println("No matching message hash found.");
                                break;
                            case "g":
                                System.out.println(cm.getSentReport());
                                break;
                            case "h":
                                if (cm.storedMessages.isEmpty()) System.out.println("No stored messages.");
                                else {
                                    int idx=1;
                                    for (var sm : cm.storedMessages) {
                                        System.out.println(idx++ + ") id=" + sm.messageId + " hash=" + sm.hash + " to=" + sm.receiver + " msg=\"" + sm.content + "\"");
                                    }
                                }
                                break;
                            case "i":
                                if (cm.disregardedMessages.isEmpty()) System.out.println("No disregarded messages.");
                                else {
                                    for (var m : cm.disregardedMessages) System.out.println(m.getFormattedTimestamp() + " " + m.getSender() + " -> " + m.getReceiver() + ": " + m.getContent());
                                }
                                break;
                            case "j":
                                cm.collectHashesAndIds();
                                System.out.println("Message Hashes:");
                                for (var hh : cm.messageHashes) System.out.println(hh);
                                System.out.println("Message IDs:");
                                for (var mid : cm.messageIds) System.out.println(mid);
                                break;
                            case "k":
                                cm.saveStoredMessagesToFile();
                                System.out.println("Stored messages saved to file.");
                                break;
                            case "q":
                                subRunning = false;
                                break;
                            default:
                                System.out.println("Invalid array option.");
                        }
                    }
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}New-Item -ItemType Directory -Force libs

# download the three core Jackson jars (example version 2.15.2)
Invoke-WebRequest "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-databind/2.15.2/jackson-databind-2.15.2.jar" -OutFile libs\jackson-databind-2.15.2.jar
Invoke-WebRequest "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-core/2.15.2/jackson-core-2.15.2.jar" -OutFile libs\jackson-core-2.15.2.jar
Invoke-WebRequest "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-annotations/2.15.2/jackson-annotations-2.15.2.jar" -OutFile libs\jackson-annotations-2.15.2.jar

# compile using the downloaded jars
$cp = "libs\*"
javac -cp $cp -d out src\com\chatapp\*.java

# run the app (include out and jars on classpath)
java -cp "out;libs\*" com.chatapp.Main