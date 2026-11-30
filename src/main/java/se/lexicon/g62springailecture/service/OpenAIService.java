package se.lexicon.g62springailecture.service;

import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

@Service
public class OpenAIService {

    private final OpenAiChatModel openAiChatModel;

    public OpenAIService(OpenAiChatModel openAiChatModel) {
        this.openAiChatModel = openAiChatModel;
    }


    public String processSimpleChatQuery(String question) {

        if (question == null || question.trim().isEmpty()) {
            throw new IllegalArgumentException("question cannot be null or empty");
        }

        try {
            return openAiChatModel.call(question);

        }catch (Exception e){
            // replace it with a more specific exception if needed
            throw new RuntimeException("Failed to process chat query", e);
        }

    }


}
