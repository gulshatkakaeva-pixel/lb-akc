package library.controller;

import library.entity.Book;
import library.service.AuthorService;
import library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// Слой представления: контроллер страницы "Книги"
@Controller
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping("/books")
    public String list(@RequestParam(required = false) Integer edit, Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("authors", authorService.findAll()); // для выпадающего списка
        model.addAttribute("book", edit == null ? new Book() : bookService.find(edit));
        return "books";
    }

    @PostMapping("/books/save")
    public String save(@RequestParam(required = false) Integer id,
                       @RequestParam String title,
                       @RequestParam Integer year,
                       @RequestParam Integer authorId) {
        bookService.save(id, title, year, authorId);
        return "redirect:/books";
    }

    @PostMapping("/books/delete")
    public String delete(@RequestParam Integer id) {
        bookService.delete(id);
        return "redirect:/books";
    }
}
