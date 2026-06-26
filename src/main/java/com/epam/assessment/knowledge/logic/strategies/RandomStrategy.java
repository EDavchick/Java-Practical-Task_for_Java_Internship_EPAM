package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.List;
import java.util.Random;

public class RandomStrategy implements QuestionSelectionStrategy{
    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        if (elements.isEmpty()) throw new IllegalArgumentException();

        Random random = new Random();
        int min = 0;
        int max = elements.size() - 1;
        int randomInRange = random.nextInt((max - min) + 1) + min;
//        System.out.println("random number in function: " + randomInRange);

        return elements.get(randomInRange);
    }
}
