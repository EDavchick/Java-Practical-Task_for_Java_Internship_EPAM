package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SequentialStrategy implements QuestionSelectionStrategy {
    private int count;
    private int increment() {
        return count++;
    }

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        if (elements.isEmpty()) throw new IllegalArgumentException();

        KnowledgeElement ke = new KnowledgeElement();
        if (count >= elements.size()) {
            count = 0;
        }
        ke = elements.get(count);
        increment();
        return ke;
    }
}


// 2 elements [0, 1] -> first selection -> 1 element
// 2 elements [0, 1] -> second selection -> 2 element
// 2 elements [0, 1] -> third selection -> 1 element
// 2 elements [0, 1] -> forth selection -> 2 element
