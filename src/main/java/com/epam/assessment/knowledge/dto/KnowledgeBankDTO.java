package com.epam.assessment.knowledge.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class KnowledgeBankDTO {
    private List<KnowledgeElementDTO> elements;
}
