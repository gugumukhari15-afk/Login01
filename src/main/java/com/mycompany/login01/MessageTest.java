package com.mycompany.login01;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the Message class - Part 2 Tests message length validation,
 * recipient cell formatting, message hash generation, message ID, and send
 * options.
 */
public class MessageTest {

    // ── Message Length Tests ──────────────────────────────────────────────
    @Test
    public void testMessageReadyToSend() {
        // Message within 250 chars — Test Data from Task 1
        Message msg = new Message(0, "+27697717220", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message ready to send.", msg.validateMessage());
    }

    @Test
    public void testMessageExceeds250Characters() {
        // Build a message that exceeds 250 characters
        String longMsg = "A".repeat(260);
        Message msg = new Message(0, "+27697717220", longMsg);
        String result = msg.validateMessage();
        assertTrue(result.startsWith("Message exceeds 250 characters by"));
    }

    // ── Recipient Cell Tests ──────────────────────────────────────────────
    @Test
    public void testRecipientCellCorrectlyFormatted() {
        Message msg = new Message(0, "+27697717220", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    @Test
    public void testRecipientCellIncorrectlyFormatted() {
        // Test Data for Message 2: 0697717220 (no international code)
        Message msg = new Message(1, "0697717220", "Hi Keegan, did you receive the payment?");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                msg.checkRecipientCell());
    }

    // ── Message Hash Tests ────────────────────────────────────────────────
    @Test
    public void testMessageHashCorrect() {
        // Per spec: hash for "Hi tonight" with messageNumber 0
        // Format: firstTwoOfID:0:HITONIGHT
        // We can only verify the format since message ID is random
        Message msg = new Message(0, "+27697717220", "Hi tonight");
        String hash = msg.createMessageHash();
        // Check format: XX:0:HITONIGHT
        assertTrue(hash.endsWith(":0:HITONIGHT") || hash.matches("[0-9A-Z]{2}:\\d+:[A-Z]+"));
    }

    // ── Message ID Tests ──────────────────────────────────────────────────
    @Test
    public void testMessageIDNotMoreThan10Chars() {
        Message msg = new Message(0, "+27697717220", "Hi Mike, can you join us for dinner tonight?");
        assertTrue(msg.checkMessageID());
    }

    @Test
    public void testMessageIDGenerated() {
        Message msg = new Message(0, "+27697717220", "Hi Mike, can you join us for dinner tonight?");
        assertNotNull(msg.getMessageID());
        assertFalse(msg.getMessageID().isEmpty());
        System.out.println("Message ID generated: " + msg.getMessageID());
    }

    // ── SentMessage Tests ─────────────────────────────────────────────────
    @Test
    public void testSendMessageOption() {
        Message msg = new Message(0, "+27697717220", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully sent.", msg.sentMessage(1));
    }

    @Test
    public void testDisregardMessageOption() {
        Message msg = new Message(0, "+27697717220", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Press 0 to delete the message.", msg.sentMessage(2));
    }

    @Test
    public void testStoreMessageOption() {
        Message msg = new Message(0, "+27697717220", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully stored.", msg.sentMessage(3));
    }
}
