package com.nextwatch.backend.service;

import com.nextwatch.backend.entity.Content;
import com.nextwatch.backend.exception.ContentNotFoundException;
import com.nextwatch.backend.repository.ContentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ContentService {

    private final ContentRepository contentRepository;

    public ContentService(ContentRepository contentRepository) {
        this.contentRepository = contentRepository;
    }

    // Get all content
    public List<Content> getAllContent() {
        return contentRepository.findAll();
    }

    // Get content by ID
    public Optional<Content> getContentById(Long id) {
        return contentRepository.findById(id);
    }

    // Create content
    public Content createContent(Content content) {
        return contentRepository.save(content);
    }

    // Update content
    public Content updateContent(Long id, Content content) {

        Content existingContent = contentRepository.findById(id)
                .orElseThrow(() -> new ContentNotFoundException("Content not found"));

        existingContent.setTitle(content.getTitle());
        existingContent.setType(content.getType());
        existingContent.setDescription(content.getDescription());
        existingContent.setGenre(content.getGenre());
        existingContent.setLanguage(content.getLanguage());
        existingContent.setReleaseDate(content.getReleaseDate());
        existingContent.setRating(content.getRating());
        existingContent.setPosterUrl(content.getPosterUrl());

        return contentRepository.save(existingContent);
    }

    // Delete content
    public void deleteContent(Long id) {

        if (!contentRepository.existsById(id)) {
    throw new ContentNotFoundException("Content not found");
}

        contentRepository.deleteById(id);
    }
}