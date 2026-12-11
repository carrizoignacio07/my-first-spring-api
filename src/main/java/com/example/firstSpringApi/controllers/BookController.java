package com.example.firstSpringApi.controllers;

import com.example.firstSpringApi.entities.Book;
import com.example.firstSpringApi.repository.BookRepository;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;
import java.util.Optional;

@RestController
public class BookController {

    private final Logger log = LoggerFactory.getLogger(BookController.class);
    private BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Fetch all books in Database (Books ArrayList)
     * http://localhost:8081/api/books
     * @return
     */
    @GetMapping("/api/books")
    public List<Book> findAll(){
        return bookRepository.findAll();
    }

    /**
     * Fetch book in Database by id
     * http://localhost:8081/api/books/1
     * Request
     * Response
     * @param id
     * @return
     */
    @GetMapping("/api/books/{id}")
    @ApiOperation("Fetch book by Primary Key id Long")
    public ResponseEntity<Book> findOneById(@ApiParam("Primary Key type Long") @PathVariable Long id) {

        Optional<Book> bookOpt = bookRepository.findById(id); // 3456546456435
        // opcion 1
        return bookOpt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Create book in Database
     * @param book
     * @param headers
     * @return ResponseEntity
     */
    @PostMapping("/api/books")
    public ResponseEntity<Book> create(@RequestBody Book book, @RequestHeader HttpHeaders headers){
        System.out.println(headers.get("User-Agent"));
        if(book.getId() != null){
            log.warn("trying to create a book with id");
            System.out.println("trying to create a book with id");
            return ResponseEntity.badRequest().build();
        }
        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            log.warn("Trying to create a book without author");
            System.out.println("Trying to create a book without author");
            return ResponseEntity.badRequest().build();
        }
        if (book.getTitle() == null || book.getTitle().isBlank()) {
            log.warn("Trying to create a book without title");
            System.out.println("Trying to create a book without title");
            return ResponseEntity.badRequest().build();
        }
        Book result = bookRepository.save(book);
        return ResponseEntity.ok(result); // el libro devuelto tiene una clave primaria
    }

    /**
     * Update book in Database by id
     * http://localhost:8081/api/books/1
     * Request
     * Response
     * @param id
     * @return ResponseEntity
     */
    @PutMapping("/api/books/{id}")
    public ResponseEntity<Book> update(@RequestBody Book book){
        if(book.getId() == null ){
            log.warn("Trying to update a non existent book");
            return ResponseEntity.badRequest().build();
        }
        if(!bookRepository.existsById(book.getId())){
            log.warn("Trying to update a non existent book");
            return ResponseEntity.notFound().build();
        }

        Book result = bookRepository.save(book);
        return ResponseEntity.ok(result); // el libro devuelto tiene una clave primaria
    }

    /**
     * Delete book in Database by id
     * http://localhost:8081/api/books/1
     * Request
     * Response
     * @param id
     * @return ResponseEntity
     */
    @DeleteMapping("/api/books/{id}")
    public ResponseEntity<Book> delete(@PathVariable Long id){

        if(!bookRepository.existsById(id)){
            log.warn("Trying to delete a non existent book");
            return ResponseEntity.notFound().build();
        }

        bookRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @ApiIgnore
    @DeleteMapping("/api/books")
    public ResponseEntity<Book> deleteAll(){
        log.info("REST Request for delete all books");
        bookRepository.deleteAll();
        return ResponseEntity.noContent().build();
    }
}