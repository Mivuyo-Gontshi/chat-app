package com.chatapp;

import java.util.*;
import java.io.*;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new ChatAppModernGUI());
    }

    // Console-based interface for assignment requirement
    private static void runConsoleApp() {
        Scanner scanner = new Scanner(System.in);
        Login login = new Login();
        List<Message> messages = loadMessages();
        boolean loggedIn = false;
        String username = "";
        String password = "";
        System.out.println("Welcome to QuickChat.");
        while (!loggedIn) {
            System.out.print("Enter username: ");
            username = scanner.nextLine();
            System.out.print("Enter password: ");
            password = scanner.nextLine();
            loggedIn = login.loginUser(username, password);
            if (!loggedIn) {
                System.out.println("Login failed. Please try again.");
            }
        }
        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("How many messages do you want to send? ");
                    int num = 0;
                    try {
                        num = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number.");
                        break;
                    }
                    for (int i = 1; i <= num; i++) {
                        System.out.print("Enter receiver for message " + i + ": ");
                        String receiver = scanner.nextLine();
                        System.out.print("Enter message " + i + ": ");
                        String msgText = scanner.nextLine();
                        Message msg = new Message(username, receiver, msgText);
                        messages.add(msg);
                        System.out.println("Message " + i + " sent: " + msg);
                    }
                    saveMessages(messages);
                    break;
                case "2":
                    System.out.println("Last 10 messages:");
                    List<Message> last10 = messages.size() > 10 ? messages.subList(messages.size() - 10, messages.size()) : messages;
                    for (Message m : last10) {
                        System.out.println(m);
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

        leftGbc.gridy++;
        javax.swing.JButton signInBtn = new javax.swing.JButton("SIGN IN");
        signInBtn.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 20));
        signInBtn.setBackground(java.awt.Color.WHITE);
        signInBtn.setForeground(new java.awt.Color(27, 163, 102));
        signInBtn.setFocusPainted(false);
        signInBtn.setPreferredSize(new java.awt.Dimension(220, 40));
        signInBtn.addActionListener(e -> showSignInDialog());
        leftPanel.add(signInBtn, leftGbc);

        // Right: Create Account
        javax.swing.JPanel rightPanel = new javax.swing.JPanel();
        rightPanel.setBackground(java.awt.Color.WHITE);
        rightPanel.setLayout(new java.awt.GridBagLayout());
        java.awt.GridBagConstraints rightGbc = new java.awt.GridBagConstraints();
        rightGbc.insets = new java.awt.Insets(10, 10, 10, 10);
        rightGbc.gridx = 0;
        rightGbc.gridy = 0;
        rightGbc.anchor = java.awt.GridBagConstraints.CENTER;

        javax.swing.JLabel createLabel = new javax.swing.JLabel("Create Account");
        createLabel.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 32));
        createLabel.setForeground(new java.awt.Color(27, 163, 102));
        rightPanel.add(createLabel, rightGbc);

    // Username label and field
    rightGbc.gridy++;
    javax.swing.JLabel usernameLabel = new javax.swing.JLabel("Username:");
    usernameLabel.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 18));
    usernameLabel.setForeground(new java.awt.Color(27, 163, 102));
    rightPanel.add(usernameLabel, rightGbc);

    rightGbc.gridy++;
    nameField = new javax.swing.JTextField();
    nameField.setFont(new java.awt.Font("SansSerif", java.awt.Font.PLAIN, 20));
    nameField.setToolTipText("Max 5 chars, must contain '_'");
    nameField.setBackground(new java.awt.Color(232, 255, 245));
    nameField.setPreferredSize(new java.awt.Dimension(400, 40));
    rightPanel.add(nameField, rightGbc);

    rightGbc.gridy++;
    nameReqLabel = new javax.swing.JLabel("Max 5 characters, must contain '_'");
    nameReqLabel.setFont(new java.awt.Font("SansSerif", java.awt.Font.ITALIC, 14));
    nameReqLabel.setForeground(java.awt.Color.GRAY);
    rightPanel.add(nameReqLabel, rightGbc);

    // Cellphone label and field
    rightGbc.gridy++;
    javax.swing.JLabel cellphoneLabel = new javax.swing.JLabel("Cellphone:");
    cellphoneLabel.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 18));
    cellphoneLabel.setForeground(new java.awt.Color(27, 163, 102));
    rightPanel.add(cellphoneLabel, rightGbc);

    rightGbc.gridy++;
    cellphoneField = new javax.swing.JTextField();
    cellphoneField.setFont(new java.awt.Font("SansSerif", java.awt.Font.PLAIN, 20));
    cellphoneField.setToolTipText("Cellphone (+27 format)");
    cellphoneField.setBackground(new java.awt.Color(232, 255, 245));
    cellphoneField.setPreferredSize(new java.awt.Dimension(400, 40));
    rightPanel.add(cellphoneField, rightGbc);

    rightGbc.gridy++;
    cellReqLabel = new javax.swing.JLabel("Format: +27XXXXXXXXX");
    cellReqLabel.setFont(new java.awt.Font("SansSerif", java.awt.Font.ITALIC, 14));
    cellReqLabel.setForeground(java.awt.Color.GRAY);
    rightPanel.add(cellReqLabel, rightGbc);

    // Password label and field
    rightGbc.gridy++;
    javax.swing.JLabel passwordLabel = new javax.swing.JLabel("Password:");
    passwordLabel.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 18));
    passwordLabel.setForeground(new java.awt.Color(27, 163, 102));
    rightPanel.add(passwordLabel, rightGbc);

    rightGbc.gridy++;
    signUpPasswordField = new javax.swing.JPasswordField();
    signUpPasswordField.setFont(new java.awt.Font("SansSerif", java.awt.Font.PLAIN, 20));
    signUpPasswordField.setToolTipText("Password (min 8 chars, 1 capital, 1 number, 1 special)");
    signUpPasswordField.setBackground(new java.awt.Color(232, 255, 245));
    signUpPasswordField.setPreferredSize(new java.awt.Dimension(400, 40));
    rightPanel.add(signUpPasswordField, rightGbc);

    rightGbc.gridy++;
    passReqLabel = new javax.swing.JLabel("Min 8 chars, 1 capital, 1 number, 1 special char");
    passReqLabel.setFont(new java.awt.Font("SansSerif", java.awt.Font.ITALIC, 14));
    passReqLabel.setForeground(java.awt.Color.GRAY);
    rightPanel.add(passReqLabel, rightGbc);

    // Sign Up button
    rightGbc.gridy++;
    javax.swing.JButton signUpBtn = new javax.swing.JButton("SIGN UP");
    signUpBtn.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 20));
    signUpBtn.setBackground(new java.awt.Color(27, 163, 102));
    signUpBtn.setForeground(java.awt.Color.WHITE);
    signUpBtn.setFocusPainted(false);
    signUpBtn.setPreferredSize(new java.awt.Dimension(220, 40));
    signUpBtn.addActionListener(e -> handleSignUp());
    rightPanel.add(signUpBtn, rightGbc);

        // Add listeners for validation
    nameField.getDocument().addDocumentListener(new FieldValidator(nameField, nameReqLabel, v -> login.checkUserName(v)));
    cellphoneField.getDocument().addDocumentListener(new FieldValidator(cellphoneField, cellReqLabel, v -> login.checkCellPhoneNumber(v)));
    signUpPasswordField.getDocument().addDocumentListener(new FieldValidator(signUpPasswordField, passReqLabel, v -> login.checkPasswordComplexity(v)));

        splitPanel.add(leftPanel);
        splitPanel.add(rightPanel);

    add(splitPanel, java.awt.BorderLayout.CENTER);

        // Custom top bar color
        getRootPane().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 5, 0, new java.awt.Color(220, 38, 56)));

        setVisible(true);
    }

    // You need to implement handleSignUp() method here
    private void handleSignUp() {
        String username = nameField.getText();
        String cellphone = cellphoneField.getText();
        String password = new String(signUpPasswordField.getPassword());
        String result = login.registerUser(username, password, cellphone, "", "");
        if (result.toLowerCase().contains("already registered") || result.toLowerCase().contains("exists") || result.toLowerCase().contains("taken")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Username or cellphone already registered. Please try different credentials.", "Registration Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        } else if (result.toLowerCase().contains("success")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Registration successful!", "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            openMessageWindow(username);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, result, "Sign Up Failed", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    // Removed duplicate handleSignUp() method to resolve compilation error.

    private void showSignInDialog() {
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(3, 2, 10, 10));
        signInNameField = new javax.swing.JTextField();
        signInPasswordField = new javax.swing.JPasswordField();
        panel.add(new javax.swing.JLabel("Username:"));
        panel.add(signInNameField);
        panel.add(new javax.swing.JLabel("Password:"));
        panel.add(signInPasswordField);

        int result = javax.swing.JOptionPane.showConfirmDialog(this, panel, "Sign In", javax.swing.JOptionPane.OK_CANCEL_OPTION, javax.swing.JOptionPane.PLAIN_MESSAGE);
        if (result == javax.swing.JOptionPane.OK_OPTION) {
            String username = signInNameField.getText();
            String password = new String(signInPasswordField.getPassword());
            javax.swing.JOptionPane.showMessageDialog(this, "Debug: About to call loginUser for username: " + username, "Debug", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            boolean isLoggedIn = login.loginUser(username, password);
            javax.swing.JOptionPane.showMessageDialog(this, "Debug: loginUser returned: " + isLoggedIn, "Debug", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            String status = login.returnLoginStatus(isLoggedIn);
            if (isLoggedIn) {
                javax.swing.JOptionPane.showMessageDialog(this, "Logged in successfully!", "Login Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                // Debug dialog to confirm openMessageWindow is called
                javax.swing.JOptionPane.showMessageDialog(this, "About to open message window for user: " + (login.getCurrentUser() != null ? login.getCurrentUser().getUsername() : username), "Debug", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                if (login.getCurrentUser() != null) {
                    openMessageWindow(login.getCurrentUser().getUsername());
                } else {
                    openMessageWindow(username);
                }
            } else {
                // Check for not registered message
                if (status.toLowerCase().contains("not registered") || status.toLowerCase().contains("no such user") || status.toLowerCase().contains("invalid")) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Credentials not registered. Please register first.", "Login Failed", javax.swing.JOptionPane.ERROR_MESSAGE);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, status, "Login Failed", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    // Simple message window using Message.java
    private void openMessageWindow(String sender) {
        javax.swing.JFrame msgFrame = new javax.swing.JFrame("Demo Chat");
        msgFrame.setSize(800, 600);
        msgFrame.setLocationRelativeTo(this);
        msgFrame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

        // Left panel: user info, search, contacts, group tabs
        javax.swing.JPanel leftPanel = new javax.swing.JPanel();
        leftPanel.setLayout(new java.awt.BorderLayout());
        leftPanel.setBackground(new java.awt.Color(235, 255, 235));

        // User info
        javax.swing.JPanel userInfoPanel = new javax.swing.JPanel();
        userInfoPanel.setLayout(new java.awt.BorderLayout());
        javax.swing.JLabel userIcon = new javax.swing.JLabel();
        userIcon.setIcon(new javax.swing.ImageIcon(new javax.swing.ImageIcon(
            new byte[0]).getImage().getScaledInstance(64, 64, java.awt.Image.SCALE_SMOOTH)));
        userIcon.setText("");
        javax.swing.JLabel userName = new javax.swing.JLabel(sender);
        userName.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 18));
        userInfoPanel.add(userIcon, java.awt.BorderLayout.WEST);
        userInfoPanel.add(userName, java.awt.BorderLayout.CENTER);
        leftPanel.add(userInfoPanel, java.awt.BorderLayout.NORTH);

        // Search bar
        javax.swing.JTextField searchField = new javax.swing.JTextField("Search...");
        leftPanel.add(searchField, java.awt.BorderLayout.CENTER);

        // Contacts/Group tabs
        javax.swing.JTabbedPane tabbedPane = new javax.swing.JTabbedPane();
        javax.swing.DefaultListModel<String> contactsModel = new javax.swing.DefaultListModel<>();
        // Example contacts (should be loaded from users in a real app)
        for (User u : login.getUsers()) {
            if (!u.getUsername().equals(sender)) contactsModel.addElement(u.getUsername());
        }
        javax.swing.JList<String> contactsList = new javax.swing.JList<>(contactsModel);
        tabbedPane.addTab("CONTACTS", new javax.swing.JScrollPane(contactsList));
        tabbedPane.addTab("GROUP", new javax.swing.JPanel());
        leftPanel.add(tabbedPane, java.awt.BorderLayout.SOUTH);

        // Right panel: chat area
        javax.swing.JPanel rightPanel = new javax.swing.JPanel();
        rightPanel.setLayout(new java.awt.BorderLayout());
        rightPanel.setBackground(java.awt.Color.WHITE);

        // Chat header (selected contact)
        javax.swing.JLabel chatHeader = new javax.swing.JLabel("Select a contact to chat");
        chatHeader.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 16));
        chatHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        rightPanel.add(chatHeader, java.awt.BorderLayout.NORTH);

        // Chat area
        javax.swing.JTextArea chatArea = new javax.swing.JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        rightPanel.add(new javax.swing.JScrollPane(chatArea), java.awt.BorderLayout.CENTER);

        // Message input and send button
        javax.swing.JPanel inputPanel = new javax.swing.JPanel(new java.awt.BorderLayout());
        javax.swing.JTextField messageField = new javax.swing.JTextField();
        javax.swing.JButton sendBtn = new javax.swing.JButton();
        sendBtn.setText("8A8A"); // Unicode for paper plane (or use an icon)
        sendBtn.setText("Send");
        inputPanel.add(messageField, java.awt.BorderLayout.CENTER);
        inputPanel.add(sendBtn, java.awt.BorderLayout.EAST);
        rightPanel.add(inputPanel, java.awt.BorderLayout.SOUTH);

        // Main split pane
        javax.swing.JSplitPane splitPane = new javax.swing.JSplitPane(
            javax.swing.JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(220);
        msgFrame.add(splitPane);

        // Load and display messages for selected contact
        List<Message> allMessages = Main.loadMessages();
        contactsList.addListSelectionListener(e -> {
            String selected = contactsList.getSelectedValue();
            if (selected != null) {
                chatHeader.setText(selected);
                chatArea.setText("");
                for (Message m : allMessages) {
                    if ((m.getSender().equals(sender) && m.getReceiver().equals(selected)) ||
                        (m.getSender().equals(selected) && m.getReceiver().equals(sender))) {
                        chatArea.append(m.toString() + "\n");
                    }
                }
            }
        });

        // Send message action
        sendBtn.addActionListener(e -> {
            String selected = contactsList.getSelectedValue();
            String content = messageField.getText();
            if (selected == null) {
                chatArea.append("\nPlease select a contact to chat with.\n");
                return;
            }
            if (content.isEmpty()) return;
            Message msg = new Message(sender, selected, content);
            allMessages.add(msg);
            Main.saveMessages(allMessages);
            chatArea.append(msg.toString() + "\n");
            messageField.setText("");
        });

        msgFrame.setVisible(true);
        msgFrame.toFront();
        msgFrame.requestFocus();
    }

    private void updateMessageArea(javax.swing.JTextArea area, List<Message> messages) {
        area.setText("");
        List<Message> last10 = messages.size() > 10 ? messages.subList(messages.size() - 10, messages.size()) : messages;
        for (Message m : last10) {
            area.append(m.toString() + "\n");
        }
    }

    // FieldValidator class for dynamic border color
    class FieldValidator implements javax.swing.event.DocumentListener {
        private final javax.swing.JTextField field;
        private final javax.swing.JLabel reqLabel;
        private final java.util.function.Function<String, Boolean> validator;

        FieldValidator(javax.swing.JTextField field, javax.swing.JLabel reqLabel, java.util.function.Function<String, Boolean> validator) {
            this.field = field;
            this.reqLabel = reqLabel;
            this.validator = validator;
        }
        FieldValidator(javax.swing.JPasswordField field, javax.swing.JLabel reqLabel, java.util.function.Function<String, Boolean> validator) {
            this.field = field;
            this.reqLabel = reqLabel;
            this.validator = validator;
        }
        @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { validate(); }
        @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { validate(); }
        @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { validate(); }
        private void validate() {
            String value = field instanceof javax.swing.JPasswordField ? new String(((javax.swing.JPasswordField)field).getPassword()) : field.getText();
            boolean valid = validator.apply(value);
            field.setBorder(javax.swing.BorderFactory.createLineBorder(valid ? java.awt.Color.GREEN : java.awt.Color.RED, 2, true));
            reqLabel.setForeground(valid ? java.awt.Color.GREEN : java.awt.Color.RED);
        }
    }
    


class ChatAppGUI extends javax.swing.JFrame {
    private final Login login = new Login();
    private javax.swing.JTextField usernameField, cellphoneField, firstNameField, lastNameField, loginUsernameField;
    private javax.swing.JPasswordField passwordField, loginPasswordField;
    private javax.swing.JTextArea resultArea;

    public ChatAppGUI() {
        setTitle("Chat App Registration & Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setLayout(new java.awt.BorderLayout());

        javax.swing.JTabbedPane tabs = new javax.swing.JTabbedPane();
        tabs.addTab("Register", createRegisterPanel());
        tabs.addTab("Login", createLoginPanel());

        resultArea = new javax.swing.JTextArea(5, 30);
        resultArea.setEditable(false);
        add(tabs, java.awt.BorderLayout.CENTER);
        add(new javax.swing.JScrollPane(resultArea), java.awt.BorderLayout.SOUTH);

        setVisible(true);
    }

    private java.awt.Component createRegisterPanel() {
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(6, 2));
        usernameField = new javax.swing.JTextField();
        passwordField = new javax.swing.JPasswordField();
        cellphoneField = new javax.swing.JTextField();
        firstNameField = new javax.swing.JTextField();
        lastNameField = new javax.swing.JTextField();

        panel.add(new javax.swing.JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new javax.swing.JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new javax.swing.JLabel("Cellphone (+27 format):"));
        panel.add(cellphoneField);
        panel.add(new javax.swing.JLabel("First Name:"));
        panel.add(firstNameField);
        panel.add(new javax.swing.JLabel("Last Name:"));
        panel.add(lastNameField);

        javax.swing.JButton registerBtn = new javax.swing.JButton("Register");
        registerBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String cellphone = cellphoneField.getText();
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String result = login.registerUser(username, password, cellphone, firstName, lastName);
            resultArea.setText("Registration Results:\n" + result);
        });
        panel.add(registerBtn);
        return panel;
    }

    private java.awt.Component createLoginPanel() {
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(3, 2));
        loginUsernameField = new javax.swing.JTextField();
        loginPasswordField = new javax.swing.JPasswordField();

        panel.add(new javax.swing.JLabel("Username:"));
        panel.add(loginUsernameField);
        panel.add(new javax.swing.JLabel("Password:"));
        panel.add(loginPasswordField);

        javax.swing.JButton loginBtn = new javax.swing.JButton("Login");
        loginBtn.addActionListener(e -> {
            String username = loginUsernameField.getText();
            String password = new String(loginPasswordField.getPassword());
            boolean isLoggedIn = login.loginUser(username, password);
            String status = login.returnLoginStatus(isLoggedIn);
            resultArea.setText("Login Status:\n" + status);
        });
        panel.add(loginBtn);
        return panel;
    }
}}