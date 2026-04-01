package com.example.ResearchAssistant.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.ResearchAssistant.dto.GeminiResponseDto;
import com.example.ResearchAssistant.dto.RequestDto;
import com.example.ResearchAssistant.dto.ResponseDto;
import com.example.ResearchAssistant.exception.UnknownOperation;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ResearchService {

    @Value("${gemini.api.url}")
    private String gemini_api_url;

    @Value("${gemini.api.key}")
    private String gemini_api_key;

    private final WebClient webclient;
    /*public ResearchService(WebClient.Builder webcBuilder){
        this.webclient=webcBuilder.build();
    }*/

    public ResponseDto ProcessContent(RequestDto request){
        String prompt=BuildPrompt(request);
        //gemini requestDto creation(most important-> try practicing this)
        Map<String,Object> requestbody=Map.of(
            "contents",List.of(
                Map.of("parts",List.of(
                    Map.of("text",prompt)
                ))
            )
        );

        GeminiResponseDto geminiResponse=GeminiResponse(requestbody);
        return ExtractContentfromGeminiResponse(geminiResponse);
       
    }
    public String BuildPrompt(RequestDto request){
        StringBuilder content=new StringBuilder();
        switch(request.getOperation()){
            case "summarize":
                content.append("Summarize the given text in a clear concise and easy to understand way.\n"+
                                        "Keep the summary short but include all key points\n" + 
                                        "Use simple language as if explaining to a beginner\n" + 
                                        "Remove unnecessary details repetition and filler content\n" + 
                                        "Preserve the original meaning and important facts\n" + 
                                        "Organize the summary in a structured way using short paragraphs or bullet style lines\n" + 
                                        "Highlight the most important ideas clearly"+
                                        "Add a one line takeaway at the end\n" +
                                        "If the text is technical explain complex terms in simple words\n\n");
                break;
            
            case "suggest":
                content.append("You are an expert at analyzing content and identifying key ideas.\n"+
                    "Read the following text and suggest relevant topics related to it.\n"+
                    "Identify the main themes and concepts present in the text\n" + 
                    "Suggest a list of important topics that are directly or indirectly related\n" +
                    "Include both basic and advanced topics if applicable\n" + 
                    "Keep the topics clear concise and meaningful\n" + 
                    "Avoid repeating similar topics\n" + 
                    "If the text is technical include related concepts that help in deeper understanding\n\n"
                );
                break;

            default:
                throw new UnknownOperation("Unknown Operation "+request.getOperation());
        }
        content.append(request.getContent());
        return content.toString();
    }
    public GeminiResponseDto GeminiResponse(Map<String,Object> requestbody){
         /**
         * Webclient is to work with external api calling
         * post -> post request
         * uri -> saying endpoint
         * bodyValue -> request body
         * retrieve -> sends the request
         * bodytomono -> says i will give you response soon
         * block -> unitll i get the response wait for it
         */
        GeminiResponseDto geminiresponse=webclient.post()
        .uri(gemini_api_url + gemini_api_key)
        .bodyValue(requestbody)
        .retrieve()
        .bodyToMono(GeminiResponseDto.class)//response as geminiresponseDto format
        .block();

        return geminiresponse;
    }
    public ResponseDto ExtractContentfromGeminiResponse(GeminiResponseDto geminiresponse){
        
        //parsing and extracting text
        RequestDto requestDto=new RequestDto();
        requestDto.setContent(
                geminiresponse
                .getCandidates().get(0)
                .getContent()
                .getParts().get(0)
                .getText()
            );

        return ResponseDto.builder()
        .response(requestDto)
        .build();
    }
}
