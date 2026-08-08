package com.aisearchdoc.backend.controller;

import com.aisearchdoc.backend.entity.Document;
import com.aisearchdoc.backend.service.DocumentService;
import com.aisearchdoc.backend.service.PdfTextExtractorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/documents")
@CrossOrigin(origins = "http://localhost:5173")
public class DocumentController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Autowired
    private DocumentService documentService;

    @Autowired
    private PdfTextExtractorService pdfTextExtractorService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file) {

        try {

            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body("Please select a file");
            }

            String fileName = file.getOriginalFilename();

            if (fileName == null || fileName.isBlank()) {
                return ResponseEntity.badRequest()
                        .body("File name is missing");
            }

            File dir = new File(uploadDir);

            if (!dir.exists()) {
                dir.mkdirs();
            }

            File destination = new File(dir, fileName);

            file.transferTo(destination);

            String extractedText =
                    pdfTextExtractorService.extractText(
                            destination.getAbsolutePath());

            System.out.println("========== EXTRACTED TEXT ==========");
            System.out.println(extractedText);
            System.out.println("====================================");

            Document document = new Document();

            document.setFileName(fileName);
            document.setFileType(file.getContentType());
            document.setFilePath(destination.getAbsolutePath());
            document.setExtractedText(extractedText);

            documentService.saveDocument(document);

            return ResponseEntity.ok(
                    "File uploaded and saved successfully: " + fileName
            );

        } catch (IOException e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError()
                    .body("File upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchDocuments(
            @RequestParam("keyword") String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Please enter a search keyword");
        }

        List<Document> results =
                documentService.searchDocuments(keyword);

        return ResponseEntity.ok(results);
    }
}