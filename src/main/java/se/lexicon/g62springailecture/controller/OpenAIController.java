package se.lexicon.g62springailecture.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import se.lexicon.g62springailecture.dto.TravelGuideEvent;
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

    // Reactive version: streams each guide section as a Server-Sent Event as soon as it is ready.
    @PostMapping(value = "/travel-guide/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<TravelGuideEvent>> generateTravelGuideStream(@RequestBody @Valid TravelParameters parameters) {
        return openAIService.generateTravelGuideReactive(parameters)
                .map(event -> ServerSentEvent.builder(event)
                        .event(event.section())
                        .build());
    }






}
