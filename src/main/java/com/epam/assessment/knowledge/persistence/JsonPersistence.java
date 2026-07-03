package com.epam.assessment.knowledge.persistence;

import com.epam.assessment.knowledge.dto.KnowledgeBankDTO;
import com.epam.assessment.knowledge.dto.KnowledgeElementDTO;
import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

@Component
public class JsonPersistence implements KnowledgeBankPersistence {
    private final Logger log = Logger.getLogger(JsonPersistence.class.getName());
    private KnowledgeElementDTO knowledgeElementDTO;
    private KnowledgeBankDTO knowledgeBankDTO;
    private ModelMapper modelMapper;
    private ObjectMapper objectMapper;
    private String dataFilePath;

    public JsonPersistence(@Value("${data.file}") String dataFilePath) {
        modelMapper = new ModelMapper();
        objectMapper = new ObjectMapper();
        this.dataFilePath = dataFilePath;

        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        modelMapper.typeMap(KnowledgeElement.class, KnowledgeElementDTO.class)
                .addMapping(KnowledgeElement::getTopic, KnowledgeElementDTO::setCategory);
        modelMapper.typeMap(KnowledgeElementDTO.class, KnowledgeElement.class)
                .addMapping(KnowledgeElementDTO::getCategory, KnowledgeElement::setTopic);
    }

    private KnowledgeBank convertToKnowledgeBank(List<KnowledgeElementDTO> knowledgeElementDTOList) {
        List<KnowledgeElement> knowledgeElements = knowledgeElementDTOList.stream()
                .map(kEDTO ->
                modelMapper.map(kEDTO, KnowledgeElement.class)).toList();

        KnowledgeBank knowledgeBank = new KnowledgeBank();
        knowledgeBank.setElements(knowledgeElements);
        return knowledgeBank;
    }

    @Override
    public KnowledgeBank load() {
        log.info("My message: Attempt to load a Knowledge Bank from elements list");

        List<KnowledgeElementDTO> elementDTOList;
        try {
            elementDTOList = objectMapper.readValue(new File(dataFilePath), new TypeReference<List<KnowledgeElementDTO>>() {});
        } catch (IOException e) {
            throw new RuntimeException();
        }

//        System.out.println(elementDTOList);
        return convertToKnowledgeBank(elementDTOList);
    }

    @Override
    public void save(KnowledgeBank knowledgeBank) {
        log.info("My message: Attempt to save a Knowledge Bank");

        List<KnowledgeElementDTO> elementDTOList = knowledgeBank.getElements().stream()
                .map(ke ->
                modelMapper.map(ke, KnowledgeElementDTO.class)).toList();
        try {
            objectMapper.writeValue(new File(dataFilePath), elementDTOList);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // /////////////////////// unnecessary functions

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
}
