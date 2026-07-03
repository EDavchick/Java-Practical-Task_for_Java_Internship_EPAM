package com.epam.assessment.knowledge;

import com.epam.assessment.knowledge.logic.strategies.QuestionSelectionStrategy;
import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.persistence.KnowledgeBankPersistence;
import com.epam.assessment.knowledge.ui.ConsoleUserInterface;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan
@PropertySource(value = "classpath:application.properties") //  ignoreResourceNotFound = true
public class KnowledgeApp {
    private KnowledgeBankPersistence knowledgeBankPersistence;
    private QuestionSelectionStrategy questionSelectionStrategy;
    private ConsoleUserInterface consoleUserInterface;

    public KnowledgeApp(
            KnowledgeBankPersistence knowledgeBankPersistence,
            QuestionSelectionStrategy questionSelectionStrategy,
            ConsoleUserInterface consoleUserInterface) {
        this.knowledgeBankPersistence = knowledgeBankPersistence;
        this.questionSelectionStrategy = questionSelectionStrategy;
        this.consoleUserInterface = consoleUserInterface;
    }

    public void run() {
        KnowledgeBank bank = knowledgeBankPersistence.load();
        consoleUserInterface.startInteractiveGame(bank);
        knowledgeBankPersistence.save(bank);
    }

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(KnowledgeApp.class);
        var app = context.getBean(KnowledgeApp.class);
        app.run();
    }
}
