package todo.project.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import todo.project.model.ToDo;
import todo.project.repository.ToDoRepository;
import todo.project.service.ToDoService;

@Controller
@RequestMapping("/todos")
public class ToDoController {

    private final ToDoService toDoService;
    private final ToDoRepository toDoRepository;

    public ToDoController(ToDoService toDoService, ToDoRepository toDoRepository) {
        this.toDoService = toDoService;
        this.toDoRepository = toDoRepository;
    }

    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("todos", toDoService.getAllToDos());
        return "todos";
    }

    // ✅ Show create form
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("todo", new ToDo());   
        return "form";
    }

  
    @PostMapping
    public String save(@Valid @ModelAttribute("todo") ToDo todo,
                       BindingResult result) {
        if (result.hasErrors()) {
            return "form";
        }
        toDoService.save(todo);
        return "redirect:/todos";
    }

    // ✅ Show edit form
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        ToDo todo = toDoService.getbyID(id).orElseThrow();
        model.addAttribute("todo", todo);
        return "form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("todo") ToDo todo,
                         BindingResult result) {

        if (result.hasErrors()) {
            return "form";
        }

        todo.setId(id);
        toDoService.save(todo);
        return "redirect:/todos";
    }


    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        toDoService.delete(id);
        return "redirect:/todos";
    }

  
    @PostMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        ToDo todo = toDoService.getbyID(id).orElseThrow();
        todo.setCompleted(!todo.isCompleted());
        toDoService.save(todo);
        return "redirect:/todos";
    }
}
