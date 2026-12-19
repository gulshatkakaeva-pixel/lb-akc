package library.service;

import library.entity.Author;
import library.entity.Book;
import library.repository.AuthorRepository;
import library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Бизнес-слой: Spring Bean для работы с книгами
@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Book find(Integer id) {
        return bookRepository.findById(id).orElseThrow();
    }

    // Добавление (id == null) или редактирование (id задан)
    public void save(Integer id, String title, Integer year, Integer authorId) {
        Author author = authorRepository.findById(authorId).orElseThrow();
        Book b = (id == null) ? new Book() : find(id);
        b.setTitle(title);
        b.setYear(year);
        b.setAuthor(author);
        bookRepository.save(b);
    }

    public void delete(Integer id) {
        bookRepository.deleteById(id);
    }
}
