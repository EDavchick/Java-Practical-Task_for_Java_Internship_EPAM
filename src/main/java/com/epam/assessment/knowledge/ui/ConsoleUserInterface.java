package com.epam.assessment.knowledge.ui;

import com.epam.assessment.knowledge.dto.KnowledgeBankDTO;
import com.epam.assessment.knowledge.dto.KnowledgeElementDTO;
import com.epam.assessment.knowledge.logic.strategies.QuestionSelectionStrategy;
import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
@Getter
@Setter
public class ConsoleUserInterface {

    private QuestionSelectionStrategy questionSelectionStrategy;
    Scanner scanner = new Scanner(System.in);

    public ConsoleUserInterface(QuestionSelectionStrategy questionSelectionStrategy) {
        this.questionSelectionStrategy = questionSelectionStrategy;
    }
    public void startInteractiveGame(KnowledgeBank knowledgeBank) {
        System.out.println("Welcome to the Knowledge Bank Application!\n" +
                "This application will test your knowledge on the following topics:\n" +
                knowledgeBank.getElements().stream()
                        .map(KnowledgeElement::getTopic).distinct().toList() + ".\n" +
                "Total questions in the knowledge bank: " +
                knowledgeBank.getElements().size() + ".\n" +
                "You will be asked questions from various categories.\n" +
                "If you want to exit, type '/exit' as your answer.\n");

        String input = "";
        KnowledgeElement knowledgeElement = null;
        while (!input.equals("/exit")) {
            System.out.print("Question: ");
            knowledgeElement =
                    questionSelectionStrategy.selectQuestion(knowledgeBank.getElements());
            System.out.println(knowledgeElement.getQuestion());

            System.out.print("\nYour answer: ");
            input = scanner.nextLine();

            if (input.equals(knowledgeElement.getAnswer())) {
                System.out.println("\nCorrect! Well done.\n");
            } else
                System.out.println("\nIncorrect. The correct answer is: " +
                        knowledgeElement.getAnswer() + "\n");

        }

        userPerformance(knowledgeBank);

        scanner.close();
    }

    public void userPerformance(KnowledgeBank knowledgeBank) {
        System.out.println("Your performance:\n" +
                "Geography - Asked: 2, Correct: 2, Percentage: 100%\n" +
                "History - Asked: 4, Correct: 3, Percentage: 75%\n" +
                "Culture - Asked: 1, Correct: 0, Percentage: 0%");

        knowledgeBank.countHistory();

    }

}
