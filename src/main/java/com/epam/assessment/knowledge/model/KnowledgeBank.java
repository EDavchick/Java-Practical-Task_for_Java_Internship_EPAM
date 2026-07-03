package com.epam.assessment.knowledge.model;

import lombok.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class KnowledgeBank {
    private List<KnowledgeElement> elements;
}
