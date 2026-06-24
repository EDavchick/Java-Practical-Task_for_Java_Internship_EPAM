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
        FixedStrategy strategy = new FixedStrategy(questionIndex);
        // 2 elements [0, 1] -> 0 strategy -> 1 element
        // 2 elements [0, 1] -> 2 strategy -> error
        if (elements.isEmpty() || questionIndex < 0 || questionIndex >= elements.size()) {
            throw new IllegalArgumentException();
        }

        KnowledgeElement knowledgeElement = new KnowledgeElement();
        knowledgeElement.setId(questionIndex + 1);
        knowledgeElement.setTopic(knowledgeElement.getTopic());
        knowledgeElement.setQuestion(knowledgeElement.getQuestion());
        knowledgeElement.setAnswer(knowledgeElement.getAnswer());
        knowledgeElement.setLastAsked(knowledgeElement.getLastAsked());
        knowledgeElement.setHistory(knowledgeElement.getHistory());
        System.out.println(knowledgeElement);
        return knowledgeElement;
    }
}
