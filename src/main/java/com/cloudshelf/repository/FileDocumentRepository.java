package com.cloudshelf.repository;

import com.cloudshelf.entity.FileDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FileDocumentRepository extends MongoRepository<FileDocument, String> {
    List<FileDocument> findByUserId(String userId);
    List<FileDocument> findByFolderId(String folderId);
}
