package by.tms.lesson5742onl.controller;

import by.tms.lesson5742onl.entity.Task;
import by.tms.lesson5742onl.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public String create(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "create-task";
    }

    @PostMapping
    public String create(Task task) {
        taskRepository.save(task);
        return "redirect:/";
    }
}
