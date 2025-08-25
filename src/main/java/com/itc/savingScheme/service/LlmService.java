package com.itc.savingScheme.service;

import com.itc.savingScheme.dto.SuggestionRequest;

public interface LlmService {
    String getSuggestions(SuggestionRequest request);

    public String getChatSuggestions(String request);
}
