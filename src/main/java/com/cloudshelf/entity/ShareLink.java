package com.cloudshelf.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "share_links")
public class ShareLink {
    @Id
    private String id;
    private String fileId;
    private String sharedBy; // userId
    private String linkUrl;
    private LocalDateTime sharedAt;
    private LocalDateTime expiresAt;
    private int accessCount;
}
