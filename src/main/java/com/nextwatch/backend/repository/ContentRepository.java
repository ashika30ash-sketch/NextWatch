package com.nextwatch.backend.repository;

import com.nextwatch.backend.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentRepository extends JpaRepository<Content, Long> {
}