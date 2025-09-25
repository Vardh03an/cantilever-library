package com.cantilever.library.controller;

import com.cantilever.library.model.Book;
import com.cantilever.library.repository.BookRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:5173")
public class BookController {
  private final BookRepository repo;
  public BookController(BookRepository repo){ this.repo=repo; }

  @GetMapping public List<Book> all(){ return repo.findAll(); }
  @PostMapping public Book add(@RequestBody Book b){ return repo.save(b); }
  @PutMapping("/{id}") public Book update(@PathVariable Long id, @RequestBody Book b){ b.setId(id); return repo.save(b); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
