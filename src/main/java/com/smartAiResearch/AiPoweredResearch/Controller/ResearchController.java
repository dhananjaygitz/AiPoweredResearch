package com.smartAiResearch.AiPoweredResearch.Controller;

import com.smartAiResearch.AiPoweredResearch.RequestDto.RequestDto;
import com.smartAiResearch.AiPoweredResearch.Service.ResearchService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("api/research")
@CrossOrigin(value = "*")
public class ResearchController {

    private final ResearchService researchService;

    public ResearchController(ResearchService researchService) {
        this.researchService = researchService;
    }

    @PostMapping()
    public ResponseEntity<Flux<String>> chat(@RequestBody RequestDto requestDto){
        return ResponseEntity.ok(researchService.summarize(requestDto));
    }

}
