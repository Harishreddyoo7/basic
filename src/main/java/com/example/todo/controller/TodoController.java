package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
  private final TodoRepository repo;

  public TodoController(TodoRepository repo) {
    this.repo = repo;
  }

  @GetMapping
  public List<Todo> all() { return repo.findAll(); }

  @PostMapping
  public ResponseEntity<Todo> create(@RequestBody Todo todo) {
    if (todo.getTitle() == null || todo.getTitle().isBlank()) {
      return ResponseEntity.badRequest().build();
    }
    Todo saved = repo.save(todo);
    return ResponseEntity.created(URI.create("/api/todos/" + saved.getId())).body(saved);
  }
}
