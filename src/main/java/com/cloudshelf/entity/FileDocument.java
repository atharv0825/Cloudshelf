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
    private String fileKey; // unique identifier in S3
    private String fileUrl; // signed or public URL
    private String contentType;
    private long size; // bytes
    private String userId; // reference to User._id
    private List<String> tags;
    private boolean isPublic;
    private LocalDateTime uploadedAt;
    private int version;
    private String aiSummary; // optional: NLP-generated file summary
}
