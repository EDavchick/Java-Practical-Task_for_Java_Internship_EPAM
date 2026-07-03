package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.List;

public class FixedStrategy implements QuestionSelectionStrategy {
    int questionIndex;

    public FixedStrategy(int questionIndex) {
        this.questionIndex = questionIndex;
    }

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        // 2 elements [0, 1] -> 0 strategy -> 1 element
        // 2 elements [0, 1] -> 2 strategy -> error
        if (elements.isEmpty() || questionIndex < 0 || questionIndex >= elements.size()) {
            throw new IllegalArgumentException();
        }

//        return getKnowledgeElement(elements);
        return elements.get(questionIndex);
    }

//    private KnowledgeElement getKnowledgeElement(List<KnowledgeElement> elements) {
//        return elements.get(questionIndex);
//    }
}
