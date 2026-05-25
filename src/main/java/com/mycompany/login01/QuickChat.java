package com.mycompany.login01;

import java.util.Scanner;

/**
 * QuickChat - Main application class Combines Part 1 (Registration & Login) and
 * Part 2 (Sending Messages)
 */
public class QuickChat {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=============================");
        System.out.println("   Welcome to QuickChat");
        System.out.println("=============================\n");

        // ── PART 1: Registration ──────────────────────────────────────────
        System.out.println("=== REGISTER ===");
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter Username (must contain '_' and be max 5 chars): ");
        String username = scanner.nextLine();

        System.out.print("Enter Password (min 8 chars, uppercase, number, special char): ");
        String password = scanner.nextLine();

        System.out.print("Enter Cell Phone Number (with international code, e.g. +27...): ");
        String cell = scanner.nextLine();

        Login user = new Login(firstName, lastName, username, password, cell);
        String regResult = user.registerUser();
        System.out.println("\n" + regResult + "\n");

        if (!regResult.contains("successful")) {
            System.out.println("Registration failed. Exiting.");
            scanner.close();
            return;
        }

        // ── PART 1: Login ─────────────────────────────────────────────────
        System.out.println("=== LOGIN ===");
        System.out.print("Enter Username: ");
        String loginUser = scanner.nextLine();

        System.out.print("Enter Password: ");
        String loginPass = scanner.nextLine();

        String loginStatus = user.returnLoginStatus(loginUser, loginPass);
        System.out.println("\n" + loginStatus + "\n");

        if (!user.loginUser(loginUser, loginPass)) {
            System.out.println("Login failed. Exiting.");
            scanner.close();
            return;
        }

        // ── PART 2: Messaging Menu ────────────────────────────────────────
        System.out.println("Welcome to QuickChat.");

        System.out.print("\nHow many messages would you like to send? ");
        int numMessages = Integer.parseInt(scanner.nextLine().trim());

        boolean running = true;

        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages (Coming Soon)");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1:
                    for (int i = 0; i < numMessages; i++) {
                        System.out.println("\n-- Message " + (i + 1) + " of " + numMessages + " --");

                        System.out.print("Enter Recipient Cell Number (with international code): ");
                        String recipient = scanner.nextLine();

                        System.out.print("Enter Message (max 250 characters): ");
                        String msgText = scanner.nextLine();

                        Message msg = new Message(i + 1, recipient, msgText);

                        // Validate message length
                        System.out.println(msg.validateMessage());
                        if (msgText.length() > 250) {
                            System.out.println("Please re-enter a shorter message.");
                            i--; // retry this message
                            continue;
                        }

                        // Validate recipient
                        System.out.println(msg.checkRecipientCell());

                        System.out.println("Message ID generated: " + msg.getMessageID());
                        System.out.println("Message Hash: " + msg.getMessageHash());

                        System.out.println("\nWhat would you like to do?");
                        System.out.println("1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message");
                        System.out.print("Choose: ");
                        int sendOption = Integer.parseInt(scanner.nextLine().trim());

                        String result = msg.sentMessage(sendOption);
                        System.out.println(result);

                        if (sendOption == 1) {
                            // Display full message details
                            System.out.println("\n--- Message Details ---");
                            System.out.println("Message ID: " + msg.getMessageID());
                            System.out.println("Message Hash: " + msg.getMessageHash());
                            System.out.println("Recipient: " + msg.getRecipient());
                            System.out.println("Message: " + msg.getMessageText());
                        }
                    }

                    System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
                    System.out.println("\n--- All Sent Messages ---");
                    System.out.println(Message.printMessages());
                    break;

                case 2:
                    System.out.println("Coming Soon.");
                    break;

                case 3:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }

        scanner.close();
    }
}
