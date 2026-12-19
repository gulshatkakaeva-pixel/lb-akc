package library.controller;

import library.entity.Author;
import library.service.AuthorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// Слой представления: контроллер страницы "Авторы"
@Controller
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // Показать список (и, если передан ?edit=ID, подставить автора в форму)
    @GetMapping("/authors")
    public String list(@RequestParam(required = false) Integer edit, Model model) {
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("author", edit == null ? new Author() : authorService.find(edit));
        return "authors";
    }

    @PostMapping("/authors/save")
    public String save(@RequestParam(required = false) Integer id,
                       @RequestParam String name,
                       @RequestParam String country) {
        authorService.save(id, name, country);
        return "redirect:/authors";
    }

    @PostMapping("/authors/delete")
    public String delete(@RequestParam Integer id) {
        authorService.delete(id);
        return "redirect:/authors";
    }
}
