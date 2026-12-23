package com.flow.moneyflow.account.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
public class TestController {

    @GetMapping
    public String getTest() {
        return "OK";
    }

    @PostMapping
    public String postTest() {
        return "POST OK";
    }
}
