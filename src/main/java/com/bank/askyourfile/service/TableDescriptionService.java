package com.bank.askyourfile.service;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

@Service
public class TableDescriptionService {

    private final OllamaChatModel chatModel;
    private final Resource dataDir;
    private final List<String> documents = new ArrayList<>();

    public TableDescriptionService(OllamaChatModel chatModel,
                                   @Value("classpath:data") Resource dataDir) {
        this.chatModel = chatModel;
        this.dataDir = dataDir;
    }

    @PostConstruct
    public void load() throws IOException {
        var folder = dataDir.getFile();
        if (folder.isDirectory()) {
            for (var file : folder.listFiles()) {
                documents.add(Files.readString(file.toPath()));
            }
        }
    }

    public String ask(String question) {
        StringBuilder prompt = new StringBuilder(question).append("\n\n");
        for (String doc : documents) {
            prompt.append(doc).append("\n---\n");
        }
        return chatModel.call(prompt.toString());
    }
}
