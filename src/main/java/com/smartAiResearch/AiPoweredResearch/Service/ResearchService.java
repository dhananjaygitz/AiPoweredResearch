package com.smartAiResearch.AiPoweredResearch.Service;


import com.smartAiResearch.AiPoweredResearch.Controller.ResearchController;
import com.smartAiResearch.AiPoweredResearch.RequestDto.RequestDto;
import com.smartAiResearch.AiPoweredResearch.errorHandling.ContentNotFoundError;
import lombok.Data;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@Data
public class ResearchService {

    @Value("classpath:/prompts/systemPrompt.st")
    private Resource systemPrompt;

    @Value("classpath:/prompts/userPrompt.st")
    private Resource userPrompt;


    private final ChatClient chatClient;

    public ResearchService(ChatClient.Builder builder){

        this.chatClient = builder.build();
    }

    public Flux<String> summarize(RequestDto requestDto){

        if (requestDto.getContent().isBlank()){
            return Flux.error(new ContentNotFoundError("Select Content First"));
        }

        return chatClient.prompt().system(s -> s.text(systemPrompt))
                .user(u -> u.text(userPrompt).param("content", requestDto.getContent())).stream().content();

    }

}
