package re.sision8_xulyngoaile_uploadsfile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BookRequest;
import re.sision8_xulyngoaile_uploadsfile.exception.ResourceNotFoundException;
import re.sision8_xulyngoaile_uploadsfile.mapper.BookMapper;
import re.sision8_xulyngoaile_uploadsfile.service.BookService;

import java.awt.print.Book;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    @PostMapping
    public ResponseEntity<?> save(@ModelAttribute BookRequest book) {
        return new ResponseEntity<>(bookService.saveBook(book), HttpStatus.CREATED);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable long id, @ModelAttribute BookRequest bookRequest) {
        return new ResponseEntity<>(bookService.updateBook(bookRequest, id), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findbyId(@Valid @PathVariable long id) throws ResourceNotFoundException {
        return new ResponseEntity<>(bookService.findBookById(id), HttpStatus.OK);
    }
}
