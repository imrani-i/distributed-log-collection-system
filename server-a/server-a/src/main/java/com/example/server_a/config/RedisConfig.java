package com.example.server_a.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        // RedisTemplate: Redis와 통신하는 도구
        RedisTemplate<String, Object> template = new RedisTemplate<>();

        // Redis 연결 정보 설정 (application.yml에서 가져옴)
        template.setConnectionFactory(connectionFactory);

        // JSON 직렬화 설정
        GenericJackson2JsonRedisSerializer serializer = new GenericJackson2JsonRedisSerializer();

        // Key는 문자열로 저장
        template.setKeySerializer(new StringRedisSerializer());

        // Value는 JSON으로 저장
        template.setValueSerializer(serializer);

        return template;
    }
}