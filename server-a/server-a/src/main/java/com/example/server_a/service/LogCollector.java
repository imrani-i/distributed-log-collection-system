package com.example.server_a.service;

import com.example.server_a.model.LogMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogCollector {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Redis에 저장될 Key 이름
    private static final String LOG_QUEUE_KEY = "application:logs";

    // 로그를 Redis에 전송하는 메서드
    public void sendLog(LogMessage logMessage) {
        try {
            // Redis List의 오른쪽 끝에 로그 추가
            String jsonLog = objectMapper.writeValueAsString(logMessage);
            redisTemplate.opsForList().rightPush(LOG_QUEUE_KEY, jsonLog);
        } catch (Exception e) {
            System.err.println("Failed to send log to Redis: " + e.getMessage());
        }
    }
}