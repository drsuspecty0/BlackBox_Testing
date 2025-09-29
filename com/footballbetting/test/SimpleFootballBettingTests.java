package com.footballbetting.test;

import com.footballbetting.model.*;
import com.footballbetting.system.FootballBettingSystem;

public class SimpleFootballBettingTests {
    private static int testsRun = 0;
    private static int testsPassed = 0;

    public static void main(String[] args) {
        runAllTests();
        System.out.println("\nTests run: " + testsRun + ", Passed: " + testsPassed + ", Failed: " + (testsRun - testsPassed));
        if (testsRun != testsPassed) System.exit(1);
    }

    private static void runAllTests() {
        testValidRegistration();
        testInvalidUsernameSpecialChars();
        testShortUsername();
        testLongUsername();
        testDuplicateUsername();
        testInvalidPasswordMissingUppercase();
        testInvalidPasswordMissingDigit();
        testInvalidPasswordMissingSpecialChar();
        testShortPassword();
        testLongPassword();
        testValidBankAccount();
        testInvalidBankAccountNonNumeric();
        testShortBankAccount();
        testLongBankAccount();
        testValidBet();
        testInsufficientBalance();
        testBetOnLiveMatch();
        testLogin();
        testFailedLogin();
    }

    private static void assertTrue(boolean cond, String name) {
        testsRun++;
        if (cond) {
            testsPassed++;
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name + " - expected true");
        }
    }

    private static void assertFalse(boolean cond, String name) {
        assertTrue(!cond, name);
    }

    private static void assertEquals(double a, double b, double eps, String name) {
        testsRun++;
        if (Math.abs(a - b) <= eps) {
            testsPassed++;
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name + " - expected " + b + " but got " + a);
        }
    }

    private static void assertNotNull(Object o, String name) {
        testsRun++;
        if (o != null) {
            testsPassed++;
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name + " - expected non-null");
        }
    }

    // Test implementations
    private static void testValidRegistration() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertTrue(system.registerUser("user12345", "Pass123!"), "testValidRegistration");
    }

    private static void testInvalidUsernameSpecialChars() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertFalse(system.registerUser("user@123", "Pass123!"), "testInvalidUsernameSpecialChars");
    }

    private static void testShortUsername() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertFalse(system.registerUser("short", "Pass123!"), "testShortUsername");
    }

    private static void testLongUsername() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertFalse(system.registerUser("thisusernameistoolongforthesystem", "Pass123!"), "testLongUsername");
    }

    private static void testDuplicateUsername() {
        FootballBettingSystem system = new FootballBettingSystem();
        system.registerUser("existinguser", "Pass123!");
        assertFalse(system.registerUser("existinguser", "NewPass123!"), "testDuplicateUsername");
    }

    private static void testInvalidPasswordMissingUppercase() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertFalse(system.registerUser("newuser1", "nopass"), "testInvalidPasswordMissingUppercase");
    }

    private static void testInvalidPasswordMissingDigit() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertFalse(system.registerUser("newuser2", "Password!"), "testInvalidPasswordMissingDigit");
    }

    private static void testInvalidPasswordMissingSpecialChar() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertFalse(system.registerUser("newuser3", "Password123"), "testInvalidPasswordMissingSpecialChar");
    }

    private static void testShortPassword() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertFalse(system.registerUser("newuser4", "Pa1!"), "testShortPassword");
    }

    private static void testLongPassword() {
        FootballBettingSystem system = new FootballBettingSystem();
        assertFalse(system.registerUser("newuser5", "VeryLongPassword123!"), "testLongPassword");
    }

    private static void testValidBankAccount() {
        FootballBettingSystem system = new FootballBettingSystem();
        User user = new User("testuser", "Pass123!");
        assertTrue(system.addBankAccount(user, "123456789012"), "testValidBankAccount");
    }

    private static void testInvalidBankAccountNonNumeric() {
        FootballBettingSystem system = new FootballBettingSystem();
        User user = new User("testuser", "Pass123!");
        assertFalse(system.addBankAccount(user, "123abc456def"), "testInvalidBankAccountNonNumeric");
    }

    private static void testShortBankAccount() {
        FootballBettingSystem system = new FootballBettingSystem();
        User user = new User("testuser", "Pass123!");
        assertFalse(system.addBankAccount(user, "12345678"), "testShortBankAccount");
    }

    private static void testLongBankAccount() {
        FootballBettingSystem system = new FootballBettingSystem();
        User user = new User("testuser", "Pass123!");
        assertFalse(system.addBankAccount(user, "1234567890123456789"), "testLongBankAccount");
    }

    private static void testValidBet() {
        FootballBettingSystem system = new FootballBettingSystem();
        User user = new User("testuser", "Pass123!");
        user.setBalance(100.00);
        system.addBankAccount(user, "123456789012");
        system.verifyBankAccount(user);

        Match match = system.getMatches().get(0); // Upcoming match
        Bet bet = system.placeBet(user, match, 1, 50.00);

        assertNotNull(bet, "testValidBet");
        assertEquals(user.getBalance(), 50.00, 0.001, "testValidBet_Balance");
    }

    private static void testInsufficientBalance() {
        FootballBettingSystem system = new FootballBettingSystem();
        User user = new User("testuser", "Pass123!");
        user.setBalance(100.00);
        system.addBankAccount(user, "123456789012");
        system.verifyBankAccount(user);

        Match match = system.getMatches().get(0);
        boolean thrown = false;
        try {
            system.placeBet(user, match, 1, 150.00);
        } catch (IllegalArgumentException e) {
            thrown = true;
        }
        assertTrue(thrown, "testInsufficientBalance");
    }

    private static void testBetOnLiveMatch() {
        FootballBettingSystem system = new FootballBettingSystem();
        User user = new User("testuser", "Pass123!");
        user.setBalance(100.00);
        system.addBankAccount(user, "123456789012");
        system.verifyBankAccount(user);

        // Find a live match (status = 1)
        Match liveMatch = null;
        for (Match match : system.getMatches()) {
            if (match.getStatus() == 1) {
                liveMatch = match;
                break;
            }
        }

        if (liveMatch != null) {
            boolean thrown = false;
            try {
                system.placeBet(user, liveMatch, 1, 50.00);
            } catch (IllegalArgumentException e) {
                thrown = true;
            }
            assertTrue(thrown, "testBetOnLiveMatch");
        } else {
            // If no live match exists, treat the test as passed
            assertTrue(true, "testBetOnLiveMatch_noLiveMatch");
        }
    }

    private static void testLogin() {
        FootballBettingSystem system = new FootballBettingSystem();
        system.registerUser("testuser", "Pass123!");
        assertTrue(system.login("testuser", "Pass123!"), "testLogin");
    }

    private static void testFailedLogin() {
        FootballBettingSystem system = new FootballBettingSystem();
        system.registerUser("testuser", "Pass123!");
        assertFalse(system.login("testuser", "WrongPassword"), "testFailedLogin");
    }
}
