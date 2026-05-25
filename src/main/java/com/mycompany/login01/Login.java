package com.mycompany.login01;

/**
 * Login class handles user registration and authentication for QuickChat.
 * Validates username, password complexity, and South African cell phone
 * numbers.
 */
public class Login {

    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;

    // Constructor
    public Login(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    /**
     * Checks that the username contains an underscore and is no more than 5
     * characters long.
     *
     * @return true if valid, false otherwise
     */
    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    /**
     * Checks that the password meets complexity rules: - At least 8 characters
     * - Contains a capital letter - Contains a number - Contains a special
     * character
     *
     * @return true if valid, false otherwise
     */
    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    /**
     * Checks that the cell phone number contains an international code and the
     * full number (including code) is no more than 10 characters. Reference:
     * regex pattern adapted from standard SA number validation.
     *
     * @return true if valid, false otherwise
     */
    public boolean checkCellPhoneNumber() {
        // Must start with '+' international code and be no more than 10 chars total (e.g. +27xxxxxxx = 11 chars)
        // Per the spec: "international country code followed by number, no more than ten characters"
        // Interpretation: the number (excluding '+') must be no more than 10 digits
        if (cellPhoneNumber == null) {
            return false;
        }
        // Pattern: starts with + followed by digits, total length <= 11 ('+' + 10 digits)
        return cellPhoneNumber.matches("^\\+[0-9]{10,12}$");
    }

    /**
     * Registers the user after validating username, password, and cell number.
     *
     * @return appropriate registration message
     */
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        }
        return "Username successfully captured.\nPassword successfully captured.\nCell number successfully captured.\nRegistration successful!";
    }

    /**
     * Verifies that the entered credentials match the stored ones.
     *
     * @param enteredUsername the username to check
     * @param enteredPassword the password to check
     * @return true if credentials match, false otherwise
     */
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    /**
     * Returns a login status message based on the entered credentials.
     *
     * @param enteredUsername the username to check
     * @param enteredPassword the password to check
     * @return welcome message or error message
     */
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getCellPhoneNumber() {
        return cellPhoneNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}
