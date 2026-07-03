package com.epam.assessment.knowledge.ui;

import com.epam.assessment.knowledge.logic.strategies.QuestionSelectionStrategy;
import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import com.epam.assessment.knowledge.model.TopicStatistics;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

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
        KnowledgeElement knowledgeElement;
        Map<String, TopicStatistics> currentResult = new HashMap<>();

        while (true) {
            System.out.print("Question: ");
            knowledgeElement =
                    questionSelectionStrategy.selectQuestion(knowledgeBank.getElements());
            System.out.println(knowledgeElement.getQuestion());

            System.out.print("\nYour answer: ");
            input = scanner.nextLine();

            if (input.equals("/exit")) break;

            String topic = knowledgeElement.getTopic();

            List<Boolean> allHistory = knowledgeElement.getHistory();
            if (allHistory == null) {
                allHistory = new ArrayList<>();
                knowledgeElement.setHistory(allHistory);
            }

            knowledgeElement.setLastAsked(LocalDateTime.now());

            if (!currentResult.containsKey(topic)) {
                currentResult.put(topic, new TopicStatistics(0, 0));
            }
            currentResult.get(topic).setAskedQuestions(currentResult.get(topic).getAskedQuestions() + 1);

            if (input.equals(knowledgeElement.getAnswer())) {
                System.out.println("\nCorrect! Well done.\n");
                currentResult.get(topic).setCorrectAnswers(currentResult.get(topic).getCorrectAnswers() + 1);
                allHistory.add(true);
            } else {
                System.out.println("\nIncorrect. The correct answer is: " + knowledgeElement.getAnswer() + "\n");
                allHistory.add(false);
            }
        }

        System.out.println("Your performance:");
        for (Map.Entry<String, TopicStatistics> statisticsEntry : currentResult.entrySet()) {
            System.out.println(statisticsEntry.getKey() + " - " + statisticsEntry.getValue());
        }

        scanner.close();
    }

}

// //
/// /
/// /            String formattedDate = lastAskedTime.atZone(ZoneOffset.UTC).format(formatter);
/// /            if (lastAskedTime == null){
/// /                lastAskedTime.format(formatter);
/// /            }
/// /            System.out.println("formattedDate " + formattedDate);
/// /            knowledgeElement.setLastAsked(lastAskedTime); // how to set a LocalDateTime?
