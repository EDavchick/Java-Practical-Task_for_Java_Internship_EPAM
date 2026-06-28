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
//    private KnowledgeBank knowledgeBank;
    private List<KnowledgeElement> knowledgeElements;

    public ConsoleUserInterface(QuestionSelectionStrategy questionSelectionStrategy) {
        this.questionSelectionStrategy = questionSelectionStrategy;
    }

    Scanner scanner = new Scanner(System.in);
    public void startInteractiveGame(KnowledgeBank knowledgeBank) {
        System.out.println("Welcome to the Knowledge Bank Application!\n" +
                "This application will test your knowledge on the following topics:\n" +
                knowledgeBank.getElements().stream().map(topic ->
                        topic.getTopic()).distinct().toList() + ".\n" +
                "Total questions in the knowledge bank: " +
                knowledgeBank.getElements().size() + ".\n" +
                "You will be asked questions from various categories.\n" +
                "If you want to exit, type '/exit' as your answer.\n");

        String input = "";
        while (!input.equals("/exit")) {
            System.out.print("Question: ");
            KnowledgeElement knowledgeElement = questionSelectionStrategy.selectQuestion(knowledgeBank.getElements());
            System.out.println(knowledgeElement.getQuestion());

            System.out.print("\nYour answer: ");
            input = scanner.nextLine();

            if (input.equals(knowledgeElement.getAnswer())) {
                System.out.println("\nCorrect! Well done.\n");
            } else
                System.out.println("\nIncorrect. The correct answer is: " +
                        knowledgeElement.getAnswer() + "\n");
        }
        scanner.close();
    }

}
