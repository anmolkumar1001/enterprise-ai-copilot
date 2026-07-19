package com.anmol.backend.service;

import com.anmol.backend.entity.ChatSession;
import com.anmol.backend.entity.Document;
import com.anmol.backend.entity.DocumentChunk;
import com.anmol.backend.repository.ChatSessionRepository;
import com.anmol.backend.repository.DocumentChunkRepository;
import com.anmol.backend.repository.DocumentRepository;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private ChatSessionRepository chatSessionRepository;

    @Autowired
    private DocumentChunkRepository documentChunkRepository;

//    @Autowired
//    private EmbeddingService embeddingService;

    public Document uploadPdf(MultipartFile file, Long sessionId) throws Exception {

        ChatSession session = chatSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        PDDocument pdf = PDDocument.load(file.getInputStream());

        PDFTextStripper stripper = new PDFTextStripper();

        String content = stripper.getText(pdf);

        pdf.close();

        Document document = new Document();

        document.setFileName(file.getOriginalFilename());
        document.setContent(content);
        document.setUploadedAt(LocalDateTime.now());

        document.setSession(session);

        // Save document first
        Document savedDocument = documentRepository.save(document);

        // ============================
        // Split PDF into chunks
        // ============================

        List<String> chunks = splitIntoChunks(content);

        int index = 0;

        for (String chunk : chunks) {

            DocumentChunk documentChunk = new DocumentChunk();

            documentChunk.setChunkText(chunk);

            documentChunk.setChunkIndex(index++);

            documentChunk.setSession(session);

            // Generate embedding
//            String embedding =
//                    embeddingService.generateEmbedding(chunk);
//
//            System.out.println(embedding);
//
//            documentChunk.setEmbedding(embedding.toString());

            documentChunkRepository.save(documentChunk);
        }

        return savedDocument;
    }

    public List<Document> getAllDocuments() {

        return documentRepository.findAllByOrderByUploadedAtDesc();
    }

    public String getAllDocumentContent() {

        List<Document> documents = documentRepository.findAll();

        StringBuilder context = new StringBuilder();

        for(Document doc : documents) {

            context.append(doc.getContent()).append("\n\n");
        }

        return context.toString();
    }

    public List<Document> getDocumentsBySession(Long sessionId) {

        ChatSession session = chatSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        return documentRepository.findBySessionOrderByUploadedAtDesc(session);
    }

    public String getDocumentContentBySession(
            Long sessionId) {

        ChatSession session =
                chatSessionRepository.findById(sessionId)
                        .orElseThrow(() ->
                                new RuntimeException("Session not found"));

        List<Document> documents =
                documentRepository.findBySessionOrderByUploadedAtDesc(session);

        StringBuilder context = new StringBuilder();

        for(Document doc : documents) {

            context.append(doc.getContent())
                    .append("\n\n");
        }

        return context.toString();
    }

    public void deleteDocument(Long id) {

        documentRepository.deleteById(id);
    }

    private List<String> splitIntoChunks(String text) {

        List<String> chunks = new ArrayList<>();

        int chunkSize = 400;

        for(int i = 0; i < text.length(); i += chunkSize) {

            chunks.add(
                    text.substring(
                            i,
                            Math.min(i + chunkSize, text.length())
                    )
            );
        }

        return chunks;
    }

    public String getRelevantChunks(Long sessionId, String question) {

        ChatSession session = chatSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        List<DocumentChunk> chunks =
                documentChunkRepository.findBySessionOrderByChunkIndex(session);

        StringBuilder result = new StringBuilder();

        // Split question into words
        String[] keywords = question.toLowerCase().split("\\s+");

        int matched = 0;

        for(DocumentChunk chunk : chunks) {

            String chunkText = chunk.getChunkText().toLowerCase();

            for(String keyword : keywords) {

                // Ignore very small words
                if(keyword.length() < 3) {
                    continue;
                }

                if(chunkText.contains(keyword)) {
                    result.append(chunk.getChunkText())
                            .append("\n\n");

                    matched++;

                    break;
                }
            }

            if(matched == 3){
                break;
            }
        }

        System.out.println("Matched Chunks = " + matched);

        // Fallback
        if (matched == 0) {

            System.out.println("No chunks matched. Using fallback.");

            for (int i = 0; i < Math.min(2, chunks.size()); i++) {

                result.append(
                        chunks.get(i).getChunkText()
                ).append("\n\n");
            }
        }

        System.out.println("Retrieved Context:");
        System.out.println(result);

        return result.toString();
    }
}