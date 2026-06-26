package com.epam.assessment.knowledge.logic.strategy;

import com.epam.assessment.knowledge.logic.strategies.RandomStrategy;
import com.epam.assessment.knowledge.logic.strategies.SequentialStrategy;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class RandomStrategyTest {
    private RandomStrategy strategy;
    private List<KnowledgeElement> elements;

    @BeforeEach
    public void setUp() {
        strategy = new RandomStrategy();
        elements = Arrays.asList(
                new KnowledgeElement(1, "Geography",
                        "What is the capital of Germany?", "Berlin"),
                new KnowledgeElement(2, "History",
                        "When did Christopher Columbus discover the Americas?", "1492")
        );
    }

    @Test
    public void testSelectQuestionRandomly() {
        KnowledgeElement firstRandomElement = strategy.selectQuestion(elements);
        Random random = new Random();
        int min = 0;
        int max = elements.size() - 1;
        int randomInRange = random.nextInt((max - min) + 1) + min;
//        System.out.println("random number in test: " + randomInRange);
        assertNotNull(firstRandomElement, "Selected question should not be null");
        assertEquals(elements.get(randomInRange).getQuestion(), firstRandomElement.getQuestion(),
                "First random selection should return the random question");

    }
}
