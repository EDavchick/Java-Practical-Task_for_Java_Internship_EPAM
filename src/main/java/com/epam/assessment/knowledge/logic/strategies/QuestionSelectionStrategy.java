package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import java.util.List;
//@Component
public interface QuestionSelectionStrategy {
    KnowledgeElement selectQuestion(List<KnowledgeElement> elements);
}
