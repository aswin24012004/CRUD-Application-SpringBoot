package com.demo.atm_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/book")
public class BookController {

    @Autowired
    private BookService service;
    

//    C -Create
    @PostMapping
    public BookModel createBook(@RequestBody BookModel book) {
        return service.save(book);
    }

//    R -> Read all
    @GetMapping()
    public List<BookModel> getAllBooks() {
        return service.getAllBooks();
    }
//	R -> Read by id
    @GetMapping("/{id}")
    public BookModel getBookById(@PathVariable long id) {
        return service.getBookById(id);
    }

//    U -> Update
    @PutMapping("/{id}")
    public BookModel updateBook(@PathVariable long id, @RequestBody BookModel book) {
        return service.updateBook(id, book);
    }

//    D -> Delete
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable long id) {
        service.deleteBook(id);
    }
}
