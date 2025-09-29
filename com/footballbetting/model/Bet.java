package com.footballbetting.model;

public class Bet {
    private User user;
    private Match match;
    private int betType; // 1=Home, 2=Draw, 3=Away, 4=Over, 5=Under
    private double stake;
    private double potentialWinnings;
    private String transactionId;
    
    public Bet(User user, Match match, int betType, double stake) {
        this.user = user;
        this.match = match;
        this.betType = betType;
        this.stake = stake;
        this.potentialWinnings = stake * match.getOdds();
        this.transactionId = "BET-" + System.currentTimeMillis();
    }
    
    // Getters
    public User getUser() { return user; }
    public Match getMatch() { return match; }
    public int getBetType() { return betType; }
    public double getStake() { return stake; }
    public double getPotentialWinnings() { return potentialWinnings; }
    public String getTransactionId() { return transactionId; }
    
    @Override
    public String toString() {
        String betTypeStr = "";
        switch(betType) {
            case 1: betTypeStr = "Home Win"; break;
            case 2: betTypeStr = "Draw"; break;
            case 3: betTypeStr = "Away Win"; break;
            case 4: betTypeStr = "Over"; break;
            case 5: betTypeStr = "Under"; break;
        }
        return "Bet on " + match.getTeam1() + " vs " + match.getTeam2() + 
               " - " + betTypeStr + " (Stake: " + stake + ", Potential Win: " + potentialWinnings + ")";
    }
}