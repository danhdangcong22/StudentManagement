package vn.edu.hcmut.cse.adsoftweng.lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import vn.edu.hcmut.cse.adsoftweng.lab.entity.Student;
import vn.edu.hcmut.cse.adsoftweng.lab.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentWebController {

    private final StudentService service;

    public StudentWebController(StudentService service) {
        this.service = service;
    }

   @GetMapping
    public String listStudents(@RequestParam(required = false) String keyword, Model model) {
        if (keyword != null) {
            model.addAttribute("students", service.searchByName(keyword));
        } else {
            model.addAttribute("students", service.getAllStudents());
        }
        return "students";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        model.addAttribute("student", service.getStudentById(id));
        return "detail";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        return "form";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        model.addAttribute("student", service.getStudentById(id));
        return "form";
    }

   @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/students";
    }
}