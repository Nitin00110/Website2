package com.example.saveditems.controller;

import com.example.saveditems.dto.SaveLinkRequest;
import com.example.saveditems.entity.SavedItem;
import com.example.saveditems.repository.SavedItemRepository;
import com.example.saveditems.service.TagGenerationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saved-items")
@CrossOrigin(origins = "*")
public class SavedItemController {

    private final SavedItemRepository repository;
    private final TagGenerationService tagGenerationService;

    public SavedItemController(SavedItemRepository repository, TagGenerationService tagGenerationService) {
        this.repository = repository;
        this.tagGenerationService = tagGenerationService;
    }

    @PostMapping
    public ResponseEntity<SavedItem> saveLink(@Valid @RequestBody SaveLinkRequest request) {
        List<String> aiTags = tagGenerationService.generateTags(request.url(), request.platform());
        SavedItem item = new SavedItem(request.url(), request.platform(), aiTags);
        SavedItem saved = repository.save(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<SavedItem>> listAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SavedItem> getById(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
