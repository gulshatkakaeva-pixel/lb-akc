package library.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

// Список книг. XML: <books><book>...</book><book>...</book></books>
@JacksonXmlRootElement(localName = "books")
public class BookList {

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "book")
    private List<Book> books;

    public BookList(List<Book> books) { this.books = books; }

    public List<Book> getBooks() { return books; }
}
