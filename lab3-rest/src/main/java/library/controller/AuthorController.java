package library.controller;

import library.entity.Author;
import library.entity.AuthorList;
import library.entity.BookList;
import library.service.AuthorService;
import library.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

// REST API для авторов: /api/authors
// produces/consumes - и JSON, и XML. Формат выбирается автоматически:
//   ответ  - по заголовку запроса Accept
//   запрос - по заголовку запроса Content-Type
@RestController
@RequestMapping(value = "/api/authors",
        produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
public class AuthorController {

    private static final String JSON = MediaType.APPLICATION_JSON_VALUE;
    private static final String XML = MediaType.APPLICATION_XML_VALUE;

    private final AuthorService authorService;
    private final BookService bookService;

    public AuthorController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    // GET /api/authors - список авторов
    @GetMapping
    public AuthorList list() {
        return new AuthorList(authorService.findAll());
    }

    // GET /api/authors/1 - один автор
    @GetMapping("/{id}")
    public Author get(@PathVariable Integer id) {
        return authorService.find(id);
    }

    // GET /api/authors/1/books - книги этого автора
    @GetMapping("/{id}/books")
    public BookList books(@PathVariable Integer id) {
        return new BookList(bookService.findByAuthor(id));
    }

    // POST /api/authors - добавить автора
    @PostMapping(consumes = {JSON, XML})
    @ResponseStatus(HttpStatus.CREATED)
    public Author create(@RequestBody Author author) {
        return authorService.create(author);
    }

    // PUT /api/authors/1 - изменить автора
    @PutMapping(value = "/{id}", consumes = {JSON, XML})
    public Author update(@PathVariable Integer id, @RequestBody Author author) {
        return authorService.update(id, author);
    }

    // DELETE /api/authors/1 - удалить автора
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        authorService.delete(id);
    }
}
