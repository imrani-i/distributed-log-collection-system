package com.example.server_a.service;

import com.example.server_a.model.LogMessage;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class LogGenerator {

    private final LogCollector logCollector;
    private final Random random = new Random();

    private final Map<String, EndpointMessages> endpointMessagesMap = new HashMap<>();


    @PostConstruct
    public void init() {
        // 각 엔드포인트에 맞는 메시지 설정
        endpointMessagesMap.put("/api/users", new EndpointMessages(
                new String[]{
                        "User profile retrieved successfully",
                        "User data updated",
                        "User authentication successful",
                        "User session validated"
                },
                new String[]{
                        "User not found",
                        "Invalid user credentials",
                        "User authentication failed"
                }
        ));

        endpointMessagesMap.put("/api/products", new EndpointMessages(
                new String[]{
                        "Product list fetched",
                        "Product details retrieved",
                        "Product inventory checked",
                        "Product search completed"
                },
                new String[]{
                        "Product not found",
                        "Product out of stock",
                        "Invalid product ID"
                }
        ));

        endpointMessagesMap.put("/api/orders", new EndpointMessages(
                new String[]{
                        "Order created successfully",
                        "Order status retrieved",
                        "Order list fetched",
                        "Order updated successfully"
                },
                new String[]{
                        "Order creation failed",
                        "Invalid order data",
                        "Order not found"
                }
        ));

        endpointMessagesMap.put("/api/payments", new EndpointMessages(
                new String[]{
                        "Payment processed successfully",
                        "Payment method validated",
                        "Payment status checked",
                        "Payment receipt generated"
                },
                new String[]{
                        "Payment gateway timeout",
                        "Insufficient funds",
                        "Payment declined",
                        "Invalid payment method"
                }
        ));

        endpointMessagesMap.put("/api/auth/login", new EndpointMessages(
                new String[]{
                        "User logged in successfully",
                        "Login token generated",
                        "Session created"
                },
                new String[]{
                        "Login failed - invalid credentials",
                        "Account locked",
                        "Login attempt blocked"
                }
        ));

        endpointMessagesMap.put("/api/cart", new EndpointMessages(
                new String[]{
                        "Item added to cart",
                        "Cart retrieved successfully",
                        "Cart updated",
                        "Cart item removed"
                },
                new String[]{
                        "Cart not found",
                        "Item out of stock",
                        "Invalid cart operation"
                }
        ));

        endpointMessagesMap.put("/api/search", new EndpointMessages(
                new String[]{
                        "Search query executed",
                        "Search results returned",
                        "Search index updated",
                        "Search completed in 45ms"
                },
                new String[]{
                        "Search service unavailable",
                        "Search timeout",
                        "Invalid search query"
                }
        ));
    }

    // 1초마다 자동 실행
    @Scheduled(fixedRate = 1000)
    public void generateRandomLog() {
        // 엔드포인트 랜덤 선택
        String[] endpoints = endpointMessagesMap.keySet().toArray(new String[0]);
        String endpoint = endpoints[random.nextInt(endpoints.length)];

        // 90% INFO, 10% ERROR
        boolean isError = random.nextInt(100) < 10;

        // 선택된 엔드포인트에 맞는 메시지 가져오기
        EndpointMessages messages = endpointMessagesMap.get(endpoint);
        String message;
        String level;

        if (isError) {
            level = "ERROR";
            message = messages.errorMessages[random.nextInt(messages.errorMessages.length)];
        } else {
            level = "INFO";
            message = messages.infoMessages[random.nextInt(messages.infoMessages.length)];
        }

        LogMessage log = LogMessage.builder()
                .serverName("SERVER-A")
                .level(level)
                .message(message)
                .timestamp(LocalDateTime.now().toString())
                .apiEndpoint(endpoint)
                .build();

        logCollector.sendLog(log);


        System.out.println("[SERVER-A] " + level + " - " + message + " (" + endpoint + ")");
    }


    private static class EndpointMessages {
        String[] infoMessages;
        String[] errorMessages;

        EndpointMessages(String[] infoMessages, String[] errorMessages) {
            this.infoMessages = infoMessages;
            this.errorMessages = errorMessages;
        }
    }
}