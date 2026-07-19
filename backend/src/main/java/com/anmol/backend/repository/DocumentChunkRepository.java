package com.anmol.backend.repository;

import com.anmol.backend.entity.ChatSession;
import com.anmol.backend.entity.DocumentChunk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentChunkRepository extends JpaRepository<DocumentChunk, Long> {

    List<DocumentChunk> findBySessionOrderByChunkIndex(ChatSession session);
}
