package com.aisearchdoc.backend.repository;

import com.aisearchdoc.backend.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    @Query("""
        SELECT d
        FROM Document d
        WHERE d.extractedText LIKE CONCAT('%', :keyword, '%')
    """)
    List<Document> searchByKeyword(@Param("keyword") String keyword);
}