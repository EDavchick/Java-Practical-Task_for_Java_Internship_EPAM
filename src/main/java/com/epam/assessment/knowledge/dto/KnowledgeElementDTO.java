package com.epam.assessment.knowledge.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/*
"id" : 3,
  "question" : "Who is the director and writer of movie Star Wars 'A New Hope'?",
  "answer" : "George Lucas",
  "category" : "Culture",
  "lastAsked" : "2026-01-30T16:51:36",
  "history" : [ true ]
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeElementDTO {
    private int id;
    private String question;
    private String answer;
    private String category; // topic
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime lastAsked;
    private List<Boolean> history;
}
