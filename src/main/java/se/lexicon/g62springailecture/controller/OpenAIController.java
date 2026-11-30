package se.lexicon.g62springailecture.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import se.lexicon.g62springailecture.dto.TravelGuideResponse;
import se.lexicon.g62springailecture.dto.TravelParameters;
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

    @PostMapping("/travel-guide")
    public String generateTravelGuide(@RequestBody @Valid TravelParameters parameters) {
        return openAIService.generateTravelGuide(parameters);
    }

    @PostMapping("/travel-guide-new")
    public String generateTravelGuideNew(@RequestBody @Valid TravelParameters parameters) {
        return openAIService.generateTravelGuideNew(parameters);
    }

    @PostMapping("/travel-guide/json")
    public TravelGuideResponse generateTravelGuideJson(@RequestBody @Valid TravelParameters parameters) {
        return openAIService.generateTravelGuideJson(parameters);
    }






}
