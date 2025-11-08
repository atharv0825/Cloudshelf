package com.cloudshelf.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "activity_logs")
public class ActivityLog {
    @Id
    private String id;
    private String userId;
    private String fileId;
    private String action; // "UPLOAD", "DELETE", "DOWNLOAD"
    private LocalDateTime timestamp;
    private String ipAddress;
}
