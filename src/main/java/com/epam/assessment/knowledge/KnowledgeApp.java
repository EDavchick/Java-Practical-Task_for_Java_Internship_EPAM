package com.epam.assessment.knowledge;

import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.persistence.KnowledgeBankPersistence;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan
@PropertySource(value = "classpath:application.properties") //  ignoreResourceNotFound = true
public class KnowledgeApp {
    private KnowledgeBankPersistence knowledgeBankPersistence;

    public KnowledgeApp(KnowledgeBankPersistence knowledgeBankPersistence) {
        this.knowledgeBankPersistence = knowledgeBankPersistence;
    }

    public void run() {
        KnowledgeBank bank = knowledgeBankPersistence.load();
    }

    public static void main(String[] args) {
//        ApplicationContext context = new AnnotationConfigApplicationContext();
//        KnowledgeApp app = context.getBean(KnowledgeApp.class);
//
//        app.run();

        var context = new AnnotationConfigApplicationContext(KnowledgeApp.class);

        var app = context.getBean(KnowledgeApp.class);
        app.run();
    }
}
