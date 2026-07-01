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

    public void countHistory() {
        //  Topic        kye Asked/value Correct
        Map<String, Map<Integer, Integer>> topicName = new HashMap<>();

        String topic;
        int asked;
        int correct;
        for (KnowledgeElement e : elements) {
            if (e.getHistory() != null) {

                e.getTopic();
                e.getHistory();
            }
        }

    }
}
