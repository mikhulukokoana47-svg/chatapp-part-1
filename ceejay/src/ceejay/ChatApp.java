package ceejay;

// ============================================================
// FILE: ChatApp.java
// PURPOSE: POE Part One - Chat Application Registration & Login
// This console app lets a user register with a validated username,
// strong password, and SA cell number, then log back in.
// All six required methods are here with simple comments.
// ============================================================

import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * The Login class holds all the validation logic and stores the registered user.
 * It contains the six required methods from the brief.
 */
class Login {
    // Stored user data (only one user for this part of the POE)
    private static String storedFirstName = "";
    private static String storedLastName = "";
    private static String storedUsername = "";
    private static String storedPassword = "";

    // ------------------------------------------------------------
    // 1. checkUserName()
    // Checks if username has an underscore (_) and is max 5 characters long.
    // Returns true if valid, false if not.
    // ------------------------------------------------------------
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // ------------------------------------------------------------
    // 2. checkPasswordComplexity()
    // Checks password strength:
    // - at least 8 characters
    // - contains at least one capital letter
    // - contains at least one number
    // - contains at least one special character (not letter or digit)
    // Returns true only if all conditions are met.
    // ------------------------------------------------------------
    public boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) return false;
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasCapital && hasNumber && hasSpecial;
    }

    // ------------------------------------------------------------
    // 3. checkCellPhoneNumber()
    // Uses regex to validate South African cell number format.
    // Must start with +27 and then exactly 9 digits.
    // Regex source: inspired by standard SA phone validation patterns.
    // ------------------------------------------------------------
    public boolean checkCellPhoneNumber(String cellNumber) {
        String saPhoneRegex = "^\\+27[0-9]{9}$";
        return Pattern.matches(saPhoneRegex, cellNumber);
    }

    // ------------------------------------------------------------
    // 4. registerUser()
    // Takes all user details, validates each field using the methods above.
    // If any validation fails, returns the exact error message as required.
    // If all good, stores the user and returns success message.
    // ------------------------------------------------------------
    public String registerUser(String firstName, String lastName, String username,
                               String password, String cellNumber) {
        // Check username
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        // Check password
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        // Check cell number
        if (!checkCellPhoneNumber(cellNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        // All valid: store the user details
        storedFirstName = firstName;
        storedLastName = lastName;
        storedUsername = username;
        storedPassword = password;
        
        return "User registered successfully.";
    }

    // ------------------------------------------------------------
    // 5. loginUser()
    // Compares entered username and password with stored credentials.
    // Returns true if they match, false otherwise.
    // ------------------------------------------------------------
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        if (storedUsername.isEmpty()) {
            return false;
        }
        return storedUsername.equals(enteredUsername) && storedPassword.equals(enteredPassword);
    }

    // ------------------------------------------------------------
    // 6. returnLoginStatus()
    // Uses loginUser() to check credentials and returns the correct
    // welcome message or error message.
    // ------------------------------------------------------------
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + storedFirstName + ", " + storedLastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Helper method to check if any user is registered (used by the menu)
    public boolean isUserRegistered() {
        return !storedUsername.isEmpty();
    }
}

// ============================================================
// MAIN CONSOLE APPLICATION
// Provides a menu: 1) Register, 2) Login, 3) Exit
// ============================================================
public class ChatApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Login loginSystem = new Login();
            boolean running = true;
            
            System.out.println("======================================");
            System.out.println("   WELCOME TO THE CHAT APP SETUP");
            System.out.println("======================================");
            
            while (running) {
                System.out.println("\n--- MAIN MENU ---");
                System.out.println("1. Register a new account");
                System.out.println("2. Login to your account");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");
                
                @SuppressWarnings("UnusedAssignment")
                int choice = 0;
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a number (1, 2, or 3).");
                    continue;
                }
                
                switch (choice) {
                    case 1 -> {
                        // REGISTER
                        System.out.println("\n--- REGISTRATION ---");
                        System.out.print("Enter first name: ");
                        String firstName = scanner.nextLine();
                        System.out.print("Enter last name: ");
                        String lastName = scanner.nextLine();
                        System.out.print("Create username (must contain '_' and be max 5 chars): ");
                        String username = scanner.nextLine();
                        System.out.print("Create password (8+ chars, 1 capital, 1 number, 1 special): ");
                        String password = scanner.nextLine();
                        System.out.print("Enter cell number (SA format: +27 followed by 9 digits, e.g., +27831234567): ");
                        String cell = scanner.nextLine();
                        
                        String result = loginSystem.registerUser(firstName, lastName, username, password, cell);
                        System.out.println("\nRESULT: " + result);
                    }
                    
                    case 2 -> {
                        // LOGIN
                        System.out.println("\n--- LOGIN ---");
                        if (!loginSystem.isUserRegistered()) {
                            System.out.println("No user registered yet. Please register first (Option 1).");
                            break;
                        }
                        System.out.print("Enter username: ");
                        String loginUser = scanner.nextLine();
                        System.out.print("Enter password: ");
                        String loginPass = scanner.nextLine();
                        
                        String status = loginSystem.returnLoginStatus(loginUser, loginPass);
                        System.out.println("\n" + status);
                    }
                    
                    case 3 -> {
                        // EXIT
                        System.out.println("Goodbye! Thanks for using the Chat App setup.");
                        running = false;
                    }
                    
                    default -> System.out.println("Invalid option. Please choose 1, 2, or 3.");
                }
            }
        }
    }
}
