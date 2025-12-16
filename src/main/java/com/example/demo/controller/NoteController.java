package com.example.demo.controller;

import com.example.demo.entity.Note;
import com.example.demo.service.NoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    // CREATE — створити нотатку
    @PostMapping
    public ResponseEntity<Note> create(@RequestBody Note note) {
        Note saved = service.save(note);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // READ — отримати всі нотатки
    @GetMapping
    public ResponseEntity<List<Note>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // READ — отримати нотатку за id
    @GetMapping("/{id}")
    public ResponseEntity<Note> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE — оновити нотатку
    @PutMapping("/{id}")
    public ResponseEntity<Note> update(
            @PathVariable Long id,
            @RequestBody Note updatedNote
    ) {
        return service.findById(id)
                .map(note -> {
                    note.setTitle(updatedNote.getTitle());
                    note.setContent(updatedNote.getContent());
                    return ResponseEntity.ok(service.save(note));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE — видалити нотатку
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}