package com.cloudshelf.repository;

import com.cloudshelf.entity.ShareLink;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ShareLinkRepository extends MongoRepository<ShareLink, String> {
    Optional<ShareLink> findByFileId(String fileId);
}
