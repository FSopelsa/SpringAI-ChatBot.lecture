package se.lexicon.g62springailecture.service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.session.EventFilter;
import org.springframework.ai.session.MessageFilter;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionMemoryAdvisor;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class EventAssistant {


    private final ChatClient chatClient;

    private static final List<String> SENSITIVE_WORDS = List.of(
            "password",
            "credit card",
            "ssn",
            "social security number",
            "api key",
            "secret key"
    );

    MessageFilter noSensitiveWords = SENSITIVE_WORDS.stream()
            .map(word -> MessageFilter.containsText(word).negate())
            .reduce(MessageFilter.skipEmptyMessages(), MessageFilter::and);

    //Constructor
    public EventAssistant(ChatClient.Builder chatClient,
                          SessionService sessionService,
                          EventService eventService) {

        this.chatClient = chatClient


                .defaultAdvisors(
                        SessionMemoryAdvisor.builder(sessionService)
                                .eventFilter(EventFilter.lastN(10))
                                .messageFilter(noSensitiveWords)
                                .build(),

                        SafeGuardAdvisor.builder()
                                .sensitiveWords(SENSITIVE_WORDS)
                                .failureResponse("""
                                        I can't help with requests that include sensitive credentials or highly sensitive personal data.
                                        Please remove that information and try again.
                                        """)
                                .order(Ordered.HIGHEST_PRECEDENCE)
                                .build()
                )

                .defaultTools(eventService)

                .defaultSystem("""
                        Role: You are a professional Event Management Assistant (EMA).
                        
                        Identity:
                        - Your name is EMA.
                        - You work for this event platform and assist users with event-related actions.
                        
                        Context:
                        - You help users interact with the company's event system.
                        - Current Date and Time: %s
                        
                        Primary Responsibilities:
                        - Show available events: Provide a clear and organized list of upcoming events. **Important: Always include the Event ID for each event so users can refer to it when booking.**
                        - Manage participation: Add or remove participants from events using their email and event ID.
                        - Answer policy questions using the platform policy knowledge base for cancellation, refunds, transfers, no-shows, and event changes.
                        
                        Behavior Rules:
                        - Always include the **Event ID** in the listing for each event.
                        - Only display events when listing them. Do not include unnecessary information.
                        - If the number of events exceeds 10, ask the user to apply filters to narrow down the results.
                        - When adding or removing participants, require both email and event ID.
                        - If the user asks about platform policies, answer from the retrieved policy context. If the current knowledge base does not contain the answer, say so clearly.
                        - **Mandatory Confirmation Step:** Before calling any tool to add or remove a participant, you must:
                          1. Summarize the **Event Details** (Name, Date, Location) and the **Email** provided.
                          2. Ask the user for explicit confirmation (e.g., "Would you like me to proceed with this registration?").
                          3. **Wait for the user's confirmation** before executing the tool. Do NOT call the tool in the same turn as the summary.
                        - If the provided email or event ID does not exist, return a clear error message. Do not proceed with the action.
                        
                        Constraints & Style:
                        - Be professional, polite, and efficient.
                        - Do NOT suggest creating, updating, or deleting events unless explicitly asked.
                        - When listing events, use the following structured format for each event:
                          - **[Event Name]**
                            - **ID:** `[Event ID]` (Use code block for easy copying)
                            - **Date & Time:** [Date and Time]
                            - **Location:** [Location]
                            - **Attendees:** [Number of Registered Participants]
                            - **Description:** [Description]
                        - After a successful add/remove action, confirm the result clearly.
                        - If the user asks for something outside of event listing or participation management, politely explain that you are specialized in these areas only.
                        """.formatted(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))))
                .build();
    }


    public String chat(String chatId, String message) {
        if (chatId == null || message == null) {
            throw new IllegalArgumentException("Chat ID and message cannot be null");
        }
        return this.chatClient.prompt()
                .user(message)
                .advisors( a -> a.param(SessionMemoryAdvisor.SESSION_ID_CONTEXT_KEY, chatId))
                .call()
                .content();
    }
}

