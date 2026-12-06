package com.vowguard.model;

public class UserProfile {
    private final String userId;
    private final String name;
    private final int relationshipMonths;
    private final double estimatedWeddingBudget;
    private final String pin;

    public UserProfile(String userId, String name, int relationshipMonths, double estimatedWeddingBudget, String pin) {
        this.userId = userId;
        this.name = name;
        this.relationshipMonths = relationshipMonths;
        this.estimatedWeddingBudget = estimatedWeddingBudget;
        this.pin = pin;
    }

    public boolean verifyPin(String inputPin) {
        return this.pin != null && this.pin.equals(inputPin);
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public int getRelationshipMonths() { return relationshipMonths; }
    public double getEstimatedWeddingBudget() { return estimatedWeddingBudget; }
    public String getPin() { return pin; }
}