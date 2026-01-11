package com.example.server_a.controller;

import com.example.server_a.model.LogMessage;
import com.example.server_a.service.LogCollector;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TestController {

    private final LogCollector logCollector;

    @GetMapping("/test")
    public String test() {
        LogMessage log = LogMessage.builder()
                .serverName("SERVER-A")
                .level("INFO")
                .message("Test API called successfully")
                .timestamp(LocalDateTime.now().toString())
                .apiEndpoint("/api/test")
                .build();

        logCollector.sendLog(log);

        return "Log sent to Redis!";
    }

    @GetMapping("/error-test")
    public String errorTest() {
        LogMessage log = LogMessage.builder()
                .serverName("SERVER-A")
                .level("ERROR")
                .message("Simulated error occurred")
                .timestamp(LocalDateTime.now().toString())
                .apiEndpoint("/api/error-test")
                .build();

        logCollector.sendLog(log);

        return "Error log sent!";
    }
}