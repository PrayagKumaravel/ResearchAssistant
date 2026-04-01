package com.example.ResearchAssistant.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)//ignores unknown properties
@JsonInclude(JsonInclude.Include.NON_NULL)//include only non null values
@Builder
public class RequestDto {
    String content;
    String operation;
}
