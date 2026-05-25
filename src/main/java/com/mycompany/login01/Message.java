package com.mycompany.login01;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 * Message class handles the creation, sending, storing, and tracking of
 * messages in the QuickChat application.
 */
public class Message {

    private String messageID;
    private int messageNumber;       // num messages sent (auto-incremented)
    private String recipient;        // cell number of recipient
    private String messageText;      // content of the message (max 250 chars)
    private String messageHash;      // auto-generated hash

    private static int totalMessagesSent = 0;
    private static ArrayList<String> sentMessages = new ArrayList<>();

    // Constructor
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }

    /**
     * Generates a random 10-digit Message ID.
     *
     * @return String of 10 random digits
     */
    private String generateMessageID() {
        Random rand = new Random();
        StringBuilder id = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            id.append(rand.nextInt(10));
        }
        return id.toString();
    }

    /**
     * Checks that the message ID is not more than 10 characters.
     *
     * @return true if valid, false otherwise
     */
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    /**
     * Checks that the recipient cell number is no more than 10 characters long
     * and starts with an international code.
     *
     * @return appropriate message string
     */
    public String checkRecipientCell() {
        if (recipient != null && recipient.matches("^\\+[0-9]{10,12}$")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    /**
     * Creates and returns a Message Hash in the format:
     * firstTwoOfID:messageNumber:FIRSTWORD LASTWORD (all caps) Example:
     * 00:0:HITONIGHT
     *
     * @return the formatted message hash string
     */
    public String createMessageHash() {
        String idPrefix = messageID.length() >= 2 ? messageID.substring(0, 2) : messageID;
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        String wordPart = words.length == 1 ? firstWord : firstWord + lastWord;
        return (idPrefix + ":" + messageNumber + ":" + wordPart).toUpperCase();
    }

    /**
     * Allows the user to choose whether to send, store, or disregard the
     * message.
     *
     * @param option 1 = Send, 2 = Disregard, 3 = Store
     * @return appropriate result message
     */
    public String sentMessage(int option) {
        String entry = "Message ID: " + messageID
                + "\nMessage Hash: " + messageHash
                + "\nRecipient: " + recipient
                + "\nMessage: " + messageText;
        switch (option) {
            case 1: // Send Message
                totalMessagesSent++;
                sentMessages.add(entry);
                return "Message successfully sent.";
            case 2: // Disregard Message
                return "Press 0 to delete the message.";
            case 3: // Store Message
                totalMessagesSent++;
                sentMessages.add("[Stored] " + entry);
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Invalid option selected.";
        }
    }

    /**
     * Returns all messages sent during the current session.
     *
     * @return formatted string of all sent messages
     */
    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent.";
        }
        StringBuilder sb = new StringBuilder();
        for (String msg : sentMessages) {
            sb.append(msg).append("\n---\n");
        }
        return sb.toString();
    }

    /**
     * Returns the total number of messages sent.
     *
     * @return total messages sent count
     */
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    /**
     * Validates the message text — must not exceed 250 characters.
     *
     * @return appropriate message string
     */
    public String validateMessage() {
        if (messageText == null) {
            return "Message exceeds 250 characters by 0; please reduce the size.";
        }
        if (messageText.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = messageText.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

    /**
     * Stores the message in a JSON file. Research reference: org.json library
     * used for JSON serialisation.
     */
    public void storeMessage() {
        JSONObject msgObj = new JSONObject();
        msgObj.put("messageID", messageID);
        msgObj.put("messageNumber", messageNumber);
        msgObj.put("messageHash", messageHash);
        msgObj.put("recipient", recipient);
        msgObj.put("message", messageText);

        JSONArray msgArray = new JSONArray();
        msgArray.put(msgObj);

        try (FileWriter file = new FileWriter("stored_messages.json", true)) {
            file.write(msgArray.toString(2));
            file.write("\n");
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    // Getters
    public String getMessageID() {
        return messageID;
    }

    public int getMessageNumber() {
        return messageNumber;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageText() {
        return messageText;
    }

    public String getMessageHash() {
        return messageHash;
    }
}
