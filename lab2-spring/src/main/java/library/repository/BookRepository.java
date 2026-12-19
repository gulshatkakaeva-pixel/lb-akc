package library.repository;

import library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

// Доступ к таблице books (реализацию генерирует Spring)
public interface BookRepository extends JpaRepository<Book, Integer> {
}
