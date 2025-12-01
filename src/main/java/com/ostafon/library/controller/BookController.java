package com.ostafon.library.controller;

import com.ostafon.library.model.dto.book.BookDto;
import com.ostafon.library.model.dto.book.CreateBookDto;
import com.ostafon.library.model.dto.book.UpdateBookDto;
import com.ostafon.library.service.interfaces.IBookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final IBookService service;

    public BookController(IBookService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> getAllBooks() {
        return service.getAllBooks();
    }
    @GetMapping("/search")
    public ResponseEntity<?> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        return service.search(title, author, category, year, sortBy, page, size);
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getBook(@PathVariable Long id) {
        return service.getBookById(id);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid CreateBookDto dto) {
        return service.createBook(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody UpdateBookDto dto
    ) {
        return service.updateBook(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return service.deleteBook(id);
    }




    @PostMapping("/bulk")
    public ResponseEntity<?> createBulk(@RequestBody List<BookDto> books) {
        return service.createBulk(books);
    }



}
