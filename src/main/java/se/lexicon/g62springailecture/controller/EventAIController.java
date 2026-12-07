package se.lexicon.g62springailecture.controller;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import se.lexicon.g62springailecture.service.EventAssistant;

@RestController
@RequestMapping("/api/v1/ai/event-chat")
@RequiredArgsConstructor
public class EventAIController {

    private final EventAssistant eventChatClient;


    @GetMapping
    public String chat(@RequestParam @NotBlank(message = "chatId cannot be blank") String chatId,
                       @RequestParam @NotBlank(message = "message cannot be blank") String message) {

        return eventChatClient.chat(chatId, message);

    }

}
