package se.lexicon.g62springailecture.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import se.lexicon.g62springailecture.service.OpenAIService;
@Slf4j
@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
public class OpenAIController {


    private final OpenAIService openAIService;


    @GetMapping("/model")
    public String processSimpleChatQuery(@RequestParam String question){
        log.info("Question: {}",question);

        return openAIService.processSimpleChatQuery(question);

    }






}
