package app.product.bt25_04.controller;

import app.product.bt25_04.reponsitory.TodoRepository;
import app.product.bt25_04.model.entity.Todo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;

    @GetMapping("/")
    public String listTodos(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        return "todos/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "todos/new";
    }

    @PostMapping("/new")
    public String createTodo(@Valid Todo todo, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "todos/new";
        }
        todoRepository.save(todo);
        return "redirect:/";
    }
}
