package library.service;

import library.entity.Author;
import library.repository.AuthorRepository;
import org.springframework.stereotype.Service;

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

    public Author find(Integer id) {
        return authorRepository.findById(id).orElseThrow();
    }

    // Добавление (id == null) или редактирование (id задан)
    public void save(Integer id, String name, String country) {
        Author a = (id == null) ? new Author() : find(id);
        a.setName(name);
        a.setCountry(country);
        authorRepository.save(a);
    }

    public void delete(Integer id) {
        authorRepository.deleteById(id);
    }
}
