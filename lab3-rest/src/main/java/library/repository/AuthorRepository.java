package library.repository;

import library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

// Доступ к таблице authors (реализацию генерирует Spring)
public interface AuthorRepository extends JpaRepository<Author, Integer> {
}
