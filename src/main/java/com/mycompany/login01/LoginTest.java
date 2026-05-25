package com.mycompany.login01;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the Login class - Part 1 Tests username formatting, password
 * complexity, cell number validation, and login functionality.
 */
public class LoginTest {

    // ── Username Tests ────────────────────────────────────────────────────
    @Test
    public void testUsernameCorrectlyFormatted() {
        // Test Data: "kyl_1" — contains underscore and is 5 chars
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "+27697717220");
        assertTrue(login.checkUserName());
    }

    @Test
    public void testUsernameIncorrectlyFormatted() {
        // Test Data: "kyle!!!!!!!" — no underscore and too long
        Login login = new Login("Mukhari", "Gugulethu", "Gugu!!!!!!!", "Ch&&sec@ke99!", "+27697717220");
        assertFalse(login.checkUserName());
    }

    // ── Password Tests ────────────────────────────────────────────────────
    @Test
    public void testPasswordMeetsComplexity() {
        // Test Data: "Ch&&sec@ke99!"
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "+27697717220");
        assertEquals("Password successfully captured.", getPasswordMessage(login));
    }

    @Test
    public void testPasswordDoesNotMeetComplexity() {
        // Test Data: "password"
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "password", "+27697717220");
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.",
                getPasswordMessage(login));
    }

    // ── Cell Phone Tests ──────────────────────────────────────────────────
    @Test
    public void testCellPhoneCorrectlyFormatted() {
        // Test Data: +27697717220
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "+27697717220");
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        // Test Data: 08966553 (no international code)
        Login login = new Login("Gugulethu", "Mukhari", "Gugul_", "Ch&&sec@ke99!", "069771");
        assertFalse(login.checkCellPhoneNumber());
    }

    // ── Login Tests ───────────────────────────────────────────────────────
    @Test
    public void testLoginSuccessful() {
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "+27697717220");
        assertTrue(login.loginUser("Gugul_", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFailed() {
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "+27697717220");
        assertFalse(login.loginUser("wrongUser", "wrongPass"));
    }

    @Test
    public void testUsernameCorrectlyFormattedReturnsTrue() {
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "+27697717220");
        assertTrue(login.checkUserName());
    }

    @Test
    public void testUsernameIncorrectlyFormattedReturnsFalse() {
        Login login = new Login("Mukhari", "Gugulethu", "Gugu!!!!!!!", "Ch&&sec@ke99!", "+27697717220");
        assertFalse(login.checkUserName());
    }

    @Test
    public void testPasswordMeetsComplexityReturnsTrue() {
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "+27697717220");
        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordDoesNotMeetComplexityReturnsFalse() {
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "password", "+27697717220");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testCellPhoneCorrectlyFormattedReturnsTrue() {
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "+27697717220");
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneIncorrectlyFormattedReturnsFalse() {
        Login login = new Login("Mukhari", "Gugulethu", "Gugul_", "Ch&&sec@ke99!", "06977172");
        assertFalse(login.checkCellPhoneNumber());
    }

    // ── Helper ────────────────────────────────────────────────────────────
    private String getPasswordMessage(Login login) {
        if (login.checkPasswordComplexity()) {
            return "Password successfully captured.";
        } else {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
    }
}
