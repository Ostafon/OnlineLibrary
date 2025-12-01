package com.ostafon.library.service.interfaces;

import com.ostafon.library.model.dto.book.BookDto;
import com.ostafon.library.model.dto.book.CreateBookDto;
import com.ostafon.library.model.dto.book.UpdateBookDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IBookService {

    ResponseEntity<?> getAllBooks();

    ResponseEntity<?> getBookById(Long id);

    ResponseEntity<?> createBook(CreateBookDto dto);

    ResponseEntity<?> updateBook(Long id, UpdateBookDto dto);

    ResponseEntity<?> deleteBook(Long id);

    ResponseEntity<?> search(
            String title,
            String author,
            String category,
            Integer year,
            String sortBy,
            Integer page,
            Integer size
    );


    ResponseEntity<?> createBulk(List<BookDto> books);
}
