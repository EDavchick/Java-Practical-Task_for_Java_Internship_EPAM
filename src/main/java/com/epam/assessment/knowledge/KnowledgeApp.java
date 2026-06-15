package com.epam.assessment.knowledge;

import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.persistence.KnowledgeBankPersistence;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class KnowledgeApp {

    private KnowledgeBankPersistence knowledgeBankPersistence;

    public KnowledgeApp(KnowledgeBankPersistence knowledgeBankPersistence) {
        this.knowledgeBankPersistence = knowledgeBankPersistence;
    }

    public void run() {
        System.out.println("Question: ....");
        KnowledgeBank bank = knowledgeBankPersistence.load();
    }

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext();
        KnowledgeApp app = context.getBean(KnowledgeApp.class);

        app.run();
    }
}
