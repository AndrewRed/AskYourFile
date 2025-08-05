package com.bank.askyourfile.controller;

import com.bank.askyourfile.service.TableDescriptionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AskController {

    private final TableDescriptionService service;

    public AskController(TableDescriptionService service) {
        this.service = service;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody String question) {
        return service.ask(question);
    }
}
