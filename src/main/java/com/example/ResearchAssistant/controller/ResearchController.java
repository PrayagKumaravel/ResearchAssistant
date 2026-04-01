package com.example.ResearchAssistant.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ResearchAssistant.dto.RequestDto;
import com.example.ResearchAssistant.dto.ResponseDto;
import com.example.ResearchAssistant.service.ResearchService;

import lombok.RequiredArgsConstructor;

//restcontroller -> controller + responsebody(response in json form)
@RestController
@RequiredArgsConstructor // or autowired at variable level
@RequestMapping("/api/research")
@CrossOrigin(origins = "*")//for any part of frontend expose this api
public class ResearchController {
    final ResearchService researchservice;

    @PostMapping("/process")
    public ResponseDto HitService(@RequestBody RequestDto request){
        return researchservice.ProcessContent(request);
    }
}
