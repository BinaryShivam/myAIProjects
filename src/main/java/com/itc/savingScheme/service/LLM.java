package com.itc.savingScheme.service;

import com.itc.savingScheme.model.Message;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.*;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * LLM (Large Language Model) service for generating responses using OpenAI's API.
 * It handles the creation of chat completions based on user messages.
 */
@Component
public class LLM {


    private static final String API_KEY = System.getenv("API_KEY");
    private static final String BASE_URL = System.getenv("BASE_URL");
    private final String MODEL = System.getenv("MODEL");
    private OpenAIClient client;

    public LLM() {

    }

    /**
     * Generates a response based on the provided messages.
     *
     * @param messages List of messages to be processed
     * @return The generated response as a String
     */
    public String generateResponse(List<Message> messages) {
        this.client = OpenAIOkHttpClient.builder()
                .apiKey(API_KEY)
                .baseUrl(BASE_URL)
                .build();

        ChatCompletionCreateParams.Builder paramsBuilder = ChatCompletionCreateParams.builder()
                .model(MODEL) // ✅ free model on OpenRouter
                .maxTokens(500)
                .temperature(0.2)
                .topP(0.5);

        for (Message message : messages) {
            if (message.getRole().equals("system")) {
                ChatCompletionSystemMessageParam systemMsg = ChatCompletionSystemMessageParam.builder()
                        .content(message.getContent())
                        .build();
                paramsBuilder.addMessage(systemMsg);
            } else if (message.getRole().equals("user")) {
                ChatCompletionUserMessageParam userMsg = ChatCompletionUserMessageParam.builder()
                        .content(message.getContent())
                        .build();
                paramsBuilder.addMessage(userMsg);
            } else {
                // For assistant or other roles, use ChatCompletionAssistantMessageParam
                ChatCompletionAssistantMessageParam assistantMsg = ChatCompletionAssistantMessageParam.builder()
                        .content(message.getContent())
                        .build();
                paramsBuilder.addMessage(assistantMsg);
            }
        }

        // Get completion response
        ChatCompletion completion = client.chat().completions().create(paramsBuilder.build());

        // Return content from first choice
        return completion.choices().get(0).message().content().get();
    }

}
