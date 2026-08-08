package com.aisearchdoc.backend.service;

import com.aisearchdoc.backend.entity.Document;
import com.aisearchdoc.backend.repository.DocumentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    public Document saveDocument(Document document) {
        return documentRepository.save(document);
    }

    public List<Document> searchDocuments(String keyword) {
        return documentRepository.searchByKeyword(keyword);
    }
}