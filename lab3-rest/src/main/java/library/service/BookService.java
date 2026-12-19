package library.service;

import library.entity.Author;
import library.entity.Book;
import library.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Бизнес-слой: Spring Bean для работы с книгами
@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public List<Book> findByAuthor(Integer authorId) {
        authorService.find(authorId); // если автора нет - 404
        return bookRepository.findByAuthorId(authorId);
    }

    public Book find(Integer id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга не найдена"));
    }

    public Book create(Book book) {
        book.setId(null); // id выдаёт база
        book.setAuthor(findAuthor(book));
        return bookRepository.save(book);
    }

    public Book update(Integer id, Book data) {
        Book b = find(id);
        b.setTitle(data.getTitle());
        b.setYear(data.getYear());
        b.setAuthor(findAuthor(data));
        return bookRepository.save(b);
    }

    public void delete(Integer id) {
        find(id); // проверяем, что книга есть (иначе 404)
        bookRepository.deleteById(id);
    }

    // В теле запроса автор передаётся как {"author": {"id": 1}}
    private Author findAuthor(Book book) {
        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Не указан автор (author.id)");
        }
        return authorService.find(book.getAuthor().getId());
    }
}
