package library.service;

import library.entity.Author;
import library.repository.AuthorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Бизнес-слой: Spring Bean для работы с авторами
@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    // Если автора нет - ответ 404
    public Author find(Integer id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Автор не найден"));
    }

    public Author create(Author author) {
        author.setId(null); // id выдаёт база
        return authorRepository.save(author);
    }

    public Author update(Integer id, Author data) {
        Author a = find(id);
        a.setName(data.getName());
        a.setCountry(data.getCountry());
        return authorRepository.save(a);
    }

    public void delete(Integer id) {
        find(id); // проверяем, что автор есть (иначе 404)
        authorRepository.deleteById(id);
    }
}
