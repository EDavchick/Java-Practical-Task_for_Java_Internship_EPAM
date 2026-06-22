package com.epam.assessment.knowledge.model;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class KnowledgeBank {
    private List<KnowledgeElement> elements;
}
