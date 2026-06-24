package com.epam.assessment.knowledge.logic;

import com.epam.assessment.knowledge.logic.strategies.FixedStrategy;
import com.epam.assessment.knowledge.logic.strategies.QuestionSelectionStrategy;
import com.epam.assessment.knowledge.logic.strategies.SequentialStrategy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StrategyConfig {
    @Bean
    public QuestionSelectionStrategy selectionStrategy(
            @Value("${question.selection.strategy}")
            String strategyName,
            @Value("${fixedstrategy.questionIndex}")
            int questionIndex
    ){
        if (strategyName.equals("FIXED")) return new FixedStrategy(questionIndex);
        else if (strategyName.equals("SEQUENTIAL")) return new SequentialStrategy();
        else throw new IllegalArgumentException("The strategy " + strategyName + " does not exist!");
    }
}
