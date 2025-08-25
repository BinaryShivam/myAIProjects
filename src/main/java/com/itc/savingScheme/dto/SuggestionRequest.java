package com.itc.savingScheme.dto;

/**
 * SuggestionRequest is a DTO class that represents the request sent by the user
 * to get financial suggestions based on their income, expenses, goal, and risk level.
 * It contains fields for monthly income, monthly expenses, financial goal, and risk level.
 */
public class SuggestionRequest {
    private double monthlyIncome;
    private double monthlyExpenses;
    private String goal;       // e.g. "retirement", "vacation", "child education"
    private String riskLevel;  // LOW, MEDIUM, HIGH

    public SuggestionRequest(double monthlyIncome, double monthlyExpenses, String goal, String riskLevel) {
        this.monthlyIncome = monthlyIncome;
        this.monthlyExpenses = monthlyExpenses;
        this.goal = goal;
        this.riskLevel = riskLevel;
    }

    public SuggestionRequest() {
        // Default constructor
    }
    public double getMonthlyIncome() {
        return monthlyIncome;
    }
    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }
    public double getMonthlyExpenses() {
        return monthlyExpenses;
    }
    public void setMonthlyExpenses(double monthlyExpenses) {
        this.monthlyExpenses = monthlyExpenses;
    }
    public String getGoal() {
        return goal;
    }
    public void setGoal(String goal) {
        this.goal = goal;
    }
    public String getRiskLevel() {
        return riskLevel;
    }
    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
    @Override
    public String toString() {
        return "SuggestionRequest{" +
                "monthlyIncome=" + monthlyIncome +
                ", monthlyExpenses=" + monthlyExpenses +
                ", goal='" + goal + '\'' +
                ", riskLevel='" + riskLevel + '\'' +
                '}';
    }
}
