package library.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

// Список авторов. XML: <authors><author>...</author><author>...</author></authors>
@JacksonXmlRootElement(localName = "authors")
public class AuthorList {

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "author")
    private List<Author> authors;

    public AuthorList(List<Author> authors) { this.authors = authors; }

    public List<Author> getAuthors() { return authors; }
}
