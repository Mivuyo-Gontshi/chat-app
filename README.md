# Chat App

A modern desktop chat application with user registration and login functionality, built using Java Swing.

## Features
- Modern split-screen GUI for registration and login
- Username, cellphone, and password validation
- Pop-up feedback for registration and login success/failure
- Prevents duplicate registration of username or cellphone
- Full-screen interface
- Unit tests for registration and login logic

## Getting Started

### Prerequisites
- Java JDK 8 or higher
- (Optional) JUnit 4 for running unit tests

### Running the Application
1. Compile the source files:
   ```
   javac src/com/chatapp/*.java
   ```
2. Run the main class:
   ```
   java -cp src com.chatapp.Main
   ```

### Running Unit Tests
1. Make sure JUnit 4 is available in your classpath.
2. Compile the test file:
   ```
   javac -cp .;junit-4.13.2.jar;src test/LoginTest.java
   ```
3. Run the tests:
   ```
   java -cp .;junit-4.13.2.jar;src;test org.junit.runner.JUnitCore com.chatapp.LoginTest
   ```

## Folder Structure
- `src/com/chatapp/` - Source code
- `test/` - Unit tests

## Authors
- Mivuyo Gontshi

## License
This project is licensed under the MIT License.
