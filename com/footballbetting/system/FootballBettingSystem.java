package com.footballbetting.system;

import com.footballbetting.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class FootballBettingSystem {
    private List<User> users;
    private List<Match> matches;
    private List<Bet> bets;
    private User currentUser;
    
    public FootballBettingSystem() {
        users = new ArrayList<>();
        matches = new ArrayList<>();
        bets = new ArrayList<>();
        initializeMatches();
    }
    
    private void initializeMatches() {
        // Sample matches
        matches.add(new Match("MCI", "LIV", 0, 2.5));
        matches.add(new Match("ARS", "CHE", 0, 1.8));
        matches.add(new Match("MUN", "TOT", 0, 2.2));
        matches.add(new Match("LEE", "AVL", 1, 3.1)); // Live match
        matches.add(new Match("WHU", "EVE", 0, 2.0));
        matches.add(new Match("NEW", "CRY", 0, 2.4));
    }
    
    // User registration with validation
    public boolean registerUser(String username, String password) {
        // Check username length (6-20 characters)
        if (username.length() < 6 || username.length() > 20) {
            return false;
        }
        
        // Check username format (alphanumeric only)
        if (!Pattern.matches("^[a-zA-Z0-9]+$", username)) {
            return false;
        }
        
        // Check if username already exists
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return false;
            }
        }
        
        // Check password requirements (8-16 chars, uppercase, digit, special char)
        if (password.length() < 8 || password.length() > 16) {
            return false;
        }
        if (!Pattern.matches(".*[A-Z].*", password)) { // uppercase
            return false;
        }
        if (!Pattern.matches(".*\\d.*", password)) { // digit
            return false;
        }
        if (!Pattern.matches(".*[!@#$%^&*()].*", password)) { // special char
            return false;
        }
        
        // Create new user
        User newUser = new User(username, password);
        users.add(newUser);
        return true;
    }
    
    // User login
    public boolean login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                return true;
            }
        }
        return false;
    }
    
    // Add bank account with validation
    public boolean addBankAccount(User user, String accountNumber) {
        BankAccount bankAccount = new BankAccount(accountNumber);
        if (bankAccount.isValid()) {
            user.setBankAccount(bankAccount);
            return true;
        }
        return false;
    }
    
    // Verify bank account
    public boolean verifyBankAccount(User user) {
        if (user.getBankAccount() != null && user.getBankAccount().isValid()) {
            user.setBankVerified(true);
            return true;
        }
        return false;
    }
    
    // Place a bet with all validations
    public Bet placeBet(User user, Match match, int betType, double stakeAmount) {
        // Check if user is verified
        if (!user.isBankVerified()) {
            throw new IllegalArgumentException("Bank verification required");
        }
        
        // Check if match is available for betting
        if (!match.isBettingAllowed()) {
            throw new IllegalArgumentException("Betting is closed for this match");
        }
        
        // Check bet type validity
        if (betType < 1 || betType > 5) {
            throw new IllegalArgumentException("Invalid bet type");
        }
        
        // Check stake amount validity
        if (stakeAmount < 1.0 || stakeAmount > 1000.0) {
            throw new IllegalArgumentException("Stake amount must be between 1.00 and 1000.00");
        }
        
        // Check if user has sufficient balance
        if (stakeAmount > user.getBalance()) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        
        // Create and process the bet
        Bet bet = new Bet(user, match, betType, stakeAmount);
        user.setBalance(user.getBalance() - stakeAmount);
        bets.add(bet);
        
        return bet;
    }
    
    // Get available matches
    public List<Match> getAvailableMatches() {
        List<Match> availableMatches = new ArrayList<>();
        for (Match match : matches) {
            if (match.isBettingAllowed()) {
                availableMatches.add(match);
            }
        }
        return availableMatches;
    }
    
    // Update match odds (simulating real-time updates)
    public void updateMatchOdds(String team1, String team2, double newOdds) {
        for (Match match : matches) {
            if (match.getTeam1().equals(team1) && match.getTeam2().equals(team2)) {
                match.setOdds(newOdds);
                break;
            }
        }
    }
    
    // Getters
    public User getCurrentUser() { return currentUser; }
    public List<Match> getMatches() { return matches; }
    public List<Bet> getBets() { return bets; }
    
    // Logout current user
    public void logout() {
        currentUser = null;
    }
}