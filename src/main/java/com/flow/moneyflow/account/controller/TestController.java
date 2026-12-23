package com.flow.moneyflow.account.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
public class TestController {

    int count = 0;

    @GetMapping
    public String getTest() {
        return "OK";
    }

    @PostMapping
    public String postTest() {
        return "POST OK";
    }

    @GetMapping("/count")
    public String get() {
        return "count : " + count;
    }

    // 동시성 테스트를 위한 엔드포인트
    @PostMapping("/count")
    public synchronized String increment() {
        count++;
        return "count complete";
    }
}
