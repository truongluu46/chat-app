package com.be.chat_app.repository;

import com.be.chat_app.entity.ActiveSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActiveSessioRepository extends JpaRepository<ActiveSession, Long> {
}
