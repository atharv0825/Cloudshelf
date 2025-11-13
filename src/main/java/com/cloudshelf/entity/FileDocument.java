package com.cloudshelf.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "files")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileDocument {
    @Id
    private String id;
    private String fileName;
    private String folderId;
    private String fileKey;
    private String fileUrl;
    private String contentType;
    private long size;
    private String userId;
    private List<String> tags;
    private boolean isPublic;
    private LocalDateTime uploadedAt;
    private int version;
    private String aiSummary; // if AI features is implemented
}
