package com.itc.savingScheme.service.impl;

import com.itc.savingScheme.dto.SuggestionRequest;
import com.itc.savingScheme.model.Message;
import com.itc.savingScheme.service.LLM;
import com.itc.savingScheme.service.LlmService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * LlmServiceImpl provides implementation for the LlmService interface.
 * It generates suggestions based on user financial data and preferences using an LLM.
 */
@Service
public class LlmServiceImpl implements LlmService {

    private final LLM llm;

    public LlmServiceImpl(LLM llm) {
        this.llm = llm;
    }

    /**
     * Generates financial suggestions based on the user's financial data and preferences.
     *
     * @param request The SuggestionRequest containing user input
     * @return A JSON string with the suggestion, recommended amount, and investment options
     */
    @Override
    public String getSuggestions(SuggestionRequest request) {
        List<Message> messages = new ArrayList<>();
        String role = "You are a financial advisor. " +
                "Your task is to suggest a suitable savings scheme based on the user's financial data and preferences.";
        String prompt = String.format(
                "Based on the following user data:\n" +
                        "- Monthly Income(INR): %.2f\n" +
                        "- Monthly Expenses(INR): %.2f\n" +
                        "- Goal: %s\n" +
                        "- Risk Level: %s\n\n" +
                        "Suggest one savings scheme in JSON format like this:\n" +
                        "{ \"suggestion\": \"short text\", \"recommendedAmount\": 12345.67, \"investmentOptions\": \"some options\" }",
                request.getMonthlyIncome(), request.getMonthlyExpenses(),
                request.getGoal(), request.getRiskLevel()
        );

        // Add system message
        messages.add(new Message("system", role));
        // Add user message
        messages.add(new Message("user", prompt));

        System.out.println("Role: "+ role + "\n" +"Prompt: "+ prompt +"\n*******************");

        String response = llm.generateResponse(messages);
        System.out.println("Response:" + response + "\n******************");

        return response;

    }

    @Override
    public String getChatSuggestions(String request) {
        List<Message> messages = new ArrayList<>();
        String role = "You are a financial advisor. " +
                "Your task is to suggest a suitable savings scheme based on the user's financial data and preferences." +
                "Suggest one savings scheme which clearly display:" +
                "suggestion: short text, recommendedAmount: value, investmentOptions: some options";
        String prompt = String.format(
                "Based on the following user data compare interest rates,\n" +
                        "lock-in periods, tax benefits, and withdrawal conditions, and suggest best saving scheme"
        );

        // Add system message
        messages.add(new Message("system", role));
        // Add user message
        messages.add(new Message("user", prompt));

        System.out.println("Role: "+ role + "\n" +"Prompt: "+ prompt +"\n*******************");

        String response = llm.generateResponse(messages);
        System.out.println("Response:" + response + "\n******************");

        return response;

    }
}
