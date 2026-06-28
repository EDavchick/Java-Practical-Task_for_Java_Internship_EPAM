package com.epam.assessment.knowledge.logic;

import com.epam.assessment.knowledge.logic.strategies.*;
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
        else if (strategyName.equals("RANDOM")) return new RandomStrategy();
        else if (strategyName.equals("ADAPTIVE")) return new AdaptiveStrategy();
        else throw new IllegalArgumentException("The strategy " + strategyName + " does not exist!");
    }
}
