package com.nextwatch.backend.controller;

import com.nextwatch.backend.entity.Content;
import com.nextwatch.backend.service.ContentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/content")
public class ContentController {

    private final ContentService contentService;

    public ContentController(ContentService contentService) {
        this.contentService = contentService;
    }

    // Get all content
    @GetMapping
    public List<Content> getAllContent() {
        return contentService.getAllContent();
    }

    // Get content by ID
    @GetMapping("/{id}")
    public Content getContentById(@PathVariable Long id) {
        return contentService.getContentById(id)
                .orElseThrow(() -> new RuntimeException("Content not found"));
    }

    // Create content
    @PostMapping
    public Content createContent(@RequestBody Content content) {
        return contentService.createContent(content);
    }

    // Update content
    @PutMapping("/{id}")
    public Content updateContent(
            @PathVariable Long id,
            @RequestBody Content content) {

        return contentService.updateContent(id, content);
    }

    // Delete content
    @DeleteMapping("/{id}")
    public String deleteContent(@PathVariable Long id) {
        contentService.deleteContent(id);
        return "Content deleted successfully";
    }
}