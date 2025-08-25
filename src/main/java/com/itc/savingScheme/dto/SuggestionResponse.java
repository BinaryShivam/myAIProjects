package com.itc.savingScheme.dto;

/**
 * SuggestionResponse is a DTO class that represents the response sent to the user
 * after processing their financial suggestion request.
 * It contains fields for the suggestion, recommended amount, and investment options.
 */
public class SuggestionResponse {
    private String suggestion;
    private double recommendedAmount;
    private String investmentOptions;

    // Default constructor
    public SuggestionResponse() {
    }

    public SuggestionResponse(String suggestion, double recommendedAmount, String investmentOptions) {
        this.suggestion = suggestion;
        this.recommendedAmount = recommendedAmount;
        this.investmentOptions = investmentOptions;
    }

    public String getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(String suggestion) {
        this.suggestion = suggestion;
    }

    public double getRecommendedAmount() {
        return recommendedAmount;
    }

    public void setRecommendedAmount(double recommendedAmount) {
        this.recommendedAmount = recommendedAmount;
    }

    public String getInvestmentOptions() {
        return investmentOptions;
    }

    public void setInvestmentOptions(String investmentOptions) {
        this.investmentOptions = investmentOptions;
    }

    @Override
    public String toString() {
        return "SuggestionResponse{" +
                "suggestion='" + suggestion + '\'' +
                ", recommendedAmount=" + recommendedAmount +
                ", investmentOptions='" + investmentOptions + '\'' +
                '}';
    }
}
