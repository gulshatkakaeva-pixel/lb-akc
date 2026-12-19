package library.controller;

import library.entity.Book;
import library.entity.BookList;
import library.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

// REST API для книг: /api/books (JSON и XML, как и для авторов)
@RestController
@RequestMapping(value = "/api/books",
        produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
public class BookController {

    private static final String JSON = MediaType.APPLICATION_JSON_VALUE;
    private static final String XML = MediaType.APPLICATION_XML_VALUE;

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET /api/books - список книг
    @GetMapping
    public BookList list() {
        return new BookList(bookService.findAll());
    }

    // GET /api/books/1 - одна книга
    @GetMapping("/{id}")
    public Book get(@PathVariable Integer id) {
        return bookService.find(id);
    }

    // POST /api/books - добавить книгу
    @PostMapping(consumes = {JSON, XML})
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody Book book) {
        return bookService.create(book);
    }

    // PUT /api/books/1 - изменить книгу
    @PutMapping(value = "/{id}", consumes = {JSON, XML})
    public Book update(@PathVariable Integer id, @RequestBody Book book) {
        return bookService.update(id, book);
    }

    // DELETE /api/books/1 - удалить книгу
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        bookService.delete(id);
    }
}
