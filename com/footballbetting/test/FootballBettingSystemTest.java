package com.footballbetting.test;

import com.footballbetting.model.*;
import com.footballbetting.system.FootballBettingSystem;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class FootballBettingSystemTest {
    private FootballBettingSystem system;

    @Before
    public void setUp() {
        system = new FootballBettingSystem();
    }
    
    @Test
    public void testValidRegistration() {
        assertTrue(system.registerUser("user12345", "Pass123!"));
    }
    
    @Test
    public void testInvalidUsernameSpecialChars() {
        assertFalse(system.registerUser("user@123", "Pass123!"));
    }
    
    @Test
    public void testShortUsername() {
        assertFalse(system.registerUser("short", "Pass123!"));
    }
    
    @Test
    public void testLongUsername() {
        assertFalse(system.registerUser("thisusernameistoolongforthesystem", "Pass123!"));
    }
    
    @Test
    public void testDuplicateUsername() {
        system.registerUser("existinguser", "Pass123!");
        assertFalse(system.registerUser("existinguser", "NewPass123!"));
    }
    
    @Test
    public void testInvalidPasswordMissingUppercase() {
        assertFalse(system.registerUser("newuser", "nopass"));
    }
    
    @Test
    public void testInvalidPasswordMissingDigit() {
        assertFalse(system.registerUser("newuser", "Password!"));
    }
    
    @Test
    public void testInvalidPasswordMissingSpecialChar() {
        assertFalse(system.registerUser("newuser", "Password123"));
    }
    
    @Test
    public void testShortPassword() {
        assertFalse(system.registerUser("newuser", "Pa1!"));
    }
    
    @Test
    public void testLongPassword() {
        assertFalse(system.registerUser("newuser", "VeryLongPassword123!"));
    }
    
    @Test
    public void testValidBankAccount() {
        User user = new User("testuser", "Pass123!");
        assertTrue(system.addBankAccount(user, "123456789012"));
    }
    
    @Test
    public void testInvalidBankAccountNonNumeric() {
        User user = new User("testuser", "Pass123!");
        assertFalse(system.addBankAccount(user, "123abc456def"));
    }
    
    @Test
    public void testShortBankAccount() {
        User user = new User("testuser", "Pass123!");
        assertFalse(system.addBankAccount(user, "12345678"));
    }
    
    @Test
    public void testLongBankAccount() {
        User user = new User("testuser", "Pass123!");
        assertFalse(system.addBankAccount(user, "1234567890123456789"));
    }
    
    @Test
    public void testValidBet() {
        User user = new User("testuser", "Pass123!");
        user.setBalance(100.00);
        system.addBankAccount(user, "123456789012");
        system.verifyBankAccount(user);
        
        Match match = system.getMatches().get(0); // Upcoming match
        Bet bet = system.placeBet(user, match, 1, 50.00);
        
        assertNotNull(bet);
        assertEquals(50.00, user.getBalance(), 0.001);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testInsufficientBalance() {
        User user = new User("testuser", "Pass123!");
        user.setBalance(100.00);
        system.addBankAccount(user, "123456789012");
        system.verifyBankAccount(user);
        
        Match match = system.getMatches().get(0);
        system.placeBet(user, match, 1, 150.00);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testBetOnLiveMatch() {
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
            system.placeBet(user, liveMatch, 1, 50.00);
        }
    }
    
    @Test
    public void testLogin() {
        system.registerUser("testuser", "Pass123!");
        assertTrue(system.login("testuser", "Pass123!"));
    }
    
    @Test
    public void testFailedLogin() {
        system.registerUser("testuser", "Pass123!");
        assertFalse(system.login("testuser", "WrongPassword"));
    }
}