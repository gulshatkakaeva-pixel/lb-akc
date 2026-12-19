package library.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.persistence.*;

// Слой данных: сущность "Книга" (таблица books)
// Корневой XML-элемент: <book>
@Entity
@Table(name = "books")
@JacksonXmlRootElement(localName = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    private Integer year;

    // Много книг -> один автор
    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
}
