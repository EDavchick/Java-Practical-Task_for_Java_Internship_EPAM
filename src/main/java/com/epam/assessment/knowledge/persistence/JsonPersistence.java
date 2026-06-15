package com.epam.assessment.knowledge.persistence;

import com.epam.assessment.knowledge.dto.KnowledgeBankDTO;
import com.epam.assessment.knowledge.dto.KnowledgeElementDTO;
import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;

@Component

public class JsonPersistence implements KnowledgeBankPersistence {
    private final Logger log = Logger.getLogger(JsonPersistence.class.getName());
    private KnowledgeElementDTO knowledgeElementDTO;
    private KnowledgeBankDTO knowledgeBankDTO;
    private ModelMapper modelMapper;
    private ObjectMapper objectMapper;
    @Value("${data.file}")
    private String appProp;


    public JsonPersistence(String dataFilePath) {
    }

//    public JsonPersistence(KnowledgeElementDTO knowledgeElementDTO, KnowledgeBankDTO knowledgeBankDTO) {
//        this.knowledgeElementDTO = knowledgeElementDTO;
//        this.knowledgeBankDTO = knowledgeBankDTO;
//    }

    private KnowledgeElementDTO convertToKnowledgeElementDTO(KnowledgeElement knowledgeElement) {
        KnowledgeElementDTO knowledgeElementDTO = modelMapper.map(knowledgeElement, KnowledgeElementDTO.class);
        knowledgeElementDTO.setQuestion(knowledgeElement.getQuestion());
        knowledgeElementDTO.setAnswer(knowledgeElement.getAnswer());
        knowledgeElementDTO.setCategory(knowledgeElement.getTopic());
        knowledgeElementDTO.setLastAsked(knowledgeElement.getLastAsked());
        knowledgeElementDTO.setHistory(knowledgeElement.getHistory());
        return knowledgeElementDTO;
    }

    private List<KnowledgeBankDTO> convertToKnowledgeBankDTO(List<KnowledgeBank> knowledgeBank) {
        return knowledgeBank.stream().map(kb ->
                modelMapper.map(knowledgeBank, KnowledgeBankDTO.class)).toList();
    }

    private KnowledgeBank convertToKnowledgeBank(KnowledgeBankDTO knowledgeBankDTO) {
        return modelMapper.map(knowledgeBankDTO, KnowledgeBank.class);
    }

    @Override
    public KnowledgeBank load() {
        log.info("Attempt to load a Knowledge Bank");

        objectMapper = new ObjectMapper();
        try {
            knowledgeBankDTO = objectMapper.readValue(
                    new File(appProp), KnowledgeBankDTO.class);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try{
            return convertToKnowledgeBank(knowledgeBankDTO);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @Override
    public void save(KnowledgeBank knowledgeBank) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
