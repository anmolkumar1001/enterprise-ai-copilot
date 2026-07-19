package com.anmol.backend.repository;

import com.anmol.backend.entity.ChatSession;
import com.anmol.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatSessionRepository extends JpaRepository<ChatSession, Long> {

//      List<ChatSession> findByUserOrderByCreatedAtDesc(User user);
        List<ChatSession> findByUserOrderByPinnedDescUpdatedAtDesc(User user);
}
