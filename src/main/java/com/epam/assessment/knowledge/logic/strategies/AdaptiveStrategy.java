package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.*;
import java.util.stream.Collectors;

public class AdaptiveStrategy implements QuestionSelectionStrategy {

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        List<KnowledgeElement> copy = new ArrayList<>(List.of());
        Map<KnowledgeElement, Integer> map = new HashMap<>();
        for (KnowledgeElement el : elements) {
            weightCalculation(el);
            copy.add(el);
            map.put(el, weightCalculation(el));
        }
        //    sort questions by weight in descending order
        Map<KnowledgeElement, Integer> sortedMap = map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new
                ));
//        System.out.println("sorted map " + sortedMap);

        //    take the top 5 questions, and select one randomly.
        //    if the number of questions is less than 5,
        //    use all questions for random selection.
        List<Map.Entry<KnowledgeElement, Integer>> entryList =
                new ArrayList<>(sortedMap.entrySet());
//        System.out.println("entryList " + entryList);
        for (Map.Entry<KnowledgeElement, Integer> entry : entryList.subList(0, 5)) {
//            Integer value = entry.getValue();
//            System.out.println(value);
            KnowledgeElement key = entry.getKey();
//            System.out.println(key);
        }

        Random random = new Random();
        int randomIndex = random.nextInt(entryList.subList(0, 5).size());
        return entryList.get(randomIndex).getKey();
    }



    public int weightCalculation(KnowledgeElement element) {
        int timeWeight;
        if (element.getLastAsked() == null) {
            timeWeight = 1;
        } else timeWeight = 0;

        int historyWeight = 0;

        if (element.getHistory() == null || element.getHistory().isEmpty()) {
            return 0;
        } else {
            for (int i = element.getHistory().size() - 1; i >= 0; i--) {
                // [ true, false, false, true, false]
                // i 0 1 2 3 4
                // index 4 3 2 1 0
                int index = element.getHistory().size() - 1 - i; // 0
                if (index >= 2) {
                    break;
                }

                if (element.getHistory().get(i).equals(true)) {
                    historyWeight += -1;
                } else historyWeight += 2;
            }
//            System.out.println("the weight is " + (timeWeight + historyWeight));
        }
        return timeWeight + historyWeight;
    }
}
