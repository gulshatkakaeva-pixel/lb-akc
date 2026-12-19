package library.repository;

import library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Доступ к таблице books (реализацию генерирует Spring)
public interface BookRepository extends JpaRepository<Book, Integer> {

    // Книги одного автора (Spring сам строит запрос по имени метода)
    List<Book> findByAuthorId(Integer authorId);
}
