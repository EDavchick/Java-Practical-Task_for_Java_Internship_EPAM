package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

//@Component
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

        // 2 elements [0, 1] -> first selection -> 1 element
        // 2 elements [0, 1] -> second selection -> 2 element
        // 2 elements [0, 1] -> third selection -> 1 element
        // 2 elements [0, 1] -> forth selection -> 2 element

        KnowledgeElement knowledgeElement = new KnowledgeElement();
        if (count < elements.size()) {
            knowledgeElement.setId(getCount());
            knowledgeElement.setTopic(elements.get(count).getTopic());
            knowledgeElement.setQuestion(elements.get(count).getQuestion());
            knowledgeElement.setAnswer(elements.get(count).getAnswer());
            knowledgeElement.setLastAsked(elements.get(count).getLastAsked());
            knowledgeElement.setHistory(elements.get(count).getHistory());
        }
        if (increment() >= elements.size()) {
            count = 0;
            knowledgeElement.setId(getCount());
            knowledgeElement.setTopic(elements.get(count).getTopic());
            knowledgeElement.setQuestion(elements.get(count).getQuestion());
            knowledgeElement.setAnswer(elements.get(count).getAnswer());
            knowledgeElement.setLastAsked(elements.get(count).getLastAsked());
            knowledgeElement.setHistory(elements.get(count).getHistory());
        }
        return knowledgeElement;
    }
}
