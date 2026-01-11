package com.example.server_a.model;



import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LogMessage {
    private String serverName;
    private String level;
    private String message;
    private String timestamp;
    private String apiEndpoint;
}