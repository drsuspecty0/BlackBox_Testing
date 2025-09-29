package com.footballbetting.model;

public class Match {
    private String team1;
    private String team2;
    private int status; // 0=Upcoming, 1=Live, 2=Completed
    private double odds;
    
    public Match(String team1, String team2, int status, double odds) {
        this.team1 = team1;
        this.team2 = team2;
        this.status = status;
        this.odds = odds;
    }
    
    // Getters
    public String getTeam1() { return team1; }
    public String getTeam2() { return team2; }
    public int getStatus() { return status; }
    public double getOdds() { return odds; }
    public void setOdds(double odds) { this.odds = odds; }
    
    public boolean isBettingAllowed() {
        return status == 0; // Only upcoming matches allow betting
    }
    
    @Override
    public String toString() {
        return team1 + " vs " + team2 + " (Odds: " + odds + ", Status: " + 
               (status == 0 ? "Upcoming" : status == 1 ? "Live" : "Completed") + ")";
    }
}