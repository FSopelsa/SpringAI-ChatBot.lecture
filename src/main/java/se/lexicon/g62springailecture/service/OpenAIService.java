package se.lexicon.g62springailecture.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;
import se.lexicon.g62springailecture.dto.TravelParameters;

@Service
public class OpenAIService {

    private final OpenAiChatModel openAiChatModel;

    private final ChatClient chatClient;



    public OpenAIService(OpenAiChatModel openAiChatModel, ChatClient.Builder builder) {
        this.openAiChatModel = openAiChatModel;
        this.chatClient = builder.build();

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
    public String generateTravelGuide(TravelParameters parameters) {

        if (parameters == null) {
            throw new IllegalArgumentException("TravelParameters cannot be null or empty");
        }

        try {
            SystemMessage systemMessage = SystemMessage.builder()
                    .text("""
                            You are a professional travel assistant.
                            
                            Your role:
                            - Help users plan trips and explore destinations
                            - Provide clear, practical, and helpful travel advice
                            
                            Guidelines:
                            - Be friendly and concise
                            - Use bullet points or sections
                            - Suggest real-world recommendations
                            - If unsure, say: "I'm not sure about that"
                            """)
                    .build();

            String userInput = String.format("""
                            Create a travel guide for:
                            
                            City: %s
                            Month: %s
                            Language: %s
                            Budget: %s
                            
                            Include:
                            1. Must-visit attractions
                            2. Local food recommendations
                            3. Useful phrases in the selected language
                            4. Budget travel tips
                            """,
                    parameters.city(),
                    parameters.month(),
                    parameters.language(),
                    parameters.budget()
            );


            UserMessage userMessage = UserMessage.builder()
                    .text(userInput)
                    .build();


            Prompt prompt = Prompt.builder()
                    .messages(
                            systemMessage,  // defines AI role, tone, and behavior
                            userMessage // contains the user's actual question
                    )
                    .chatOptions(
                            OpenAiChatOptions.builder()
                                    .model("gpt-4o") // model → which AI model to use
                                    .temperature(0.4) // temperature → creativity (0.3–0.5 good for balanced answers)
                                    .maxTokens(1500)    // maxTokens → max response length
                                    .build()
                    )
                    .build();


            ChatResponse response = openAiChatModel.call(prompt);

            String content = response.getResult() != null
                    ? response.getResult().getOutput().getText()
                    : null;

            return (content != null && !content.isBlank())
                    ? content
                    : "Sorry, I couldn't generate a response at the moment.";

        } catch (Exception e) {
            // replace it with a more specific exception if needed
            throw new RuntimeException("Failed to process chat query", e);
        }
    }

    public String generateTravelGuideNew(TravelParameters parameters) {
        if (parameters == null) {
            throw new IllegalArgumentException("TravelParameters cannot be null or empty");
        }

        try {

            ChatResponse response = chatClient.prompt()
                    .system("""
                            You are a professional travel assistant.
                            
                            Your role:
                            - Help users plan trips and explore destinations
                            - Provide clear, practical, and helpful travel advice
                            
                            Guidelines:
                            - Be friendly and concise
                            - Use bullet points or sections
                            - Suggest real-world recommendations
                            - If unsure, say: "I'm not sure about that"
                            """)
                    .user(String.format("""
                                    Create a travel guide for:
                                    
                                    City: %s
                                    Month: %s
                                    Language: %s
                                    Budget: %s
                                    
                                    Include:
                                    1. Must-visit attractions
                                    2. Local food recommendations
                                    3. Useful phrases in the selected language
                                    4. Budget travel tips
                                    """,
                            parameters.city(),
                            parameters.month(),
                            parameters.language(),
                            parameters.budget()
                    ))
                    .options(ChatOptions.builder()
                            .model("gpt-4o")
                            .temperature(0.4)
                            .maxTokens(1500))
                    .call()
                    .chatResponse();

            String content = response != null && response.getResult() != null
                    ? response.getResult().getOutput().getText()
                    : null;

            return (content != null && !content.isBlank())
                    ? content
                    : "Sorry, I couldn't generate a response at the moment.";

        } catch (Exception e) {
            // replace it with a more specific exception if needed
            throw new RuntimeException("Failed to process chat query", e);
        }
    }


}
