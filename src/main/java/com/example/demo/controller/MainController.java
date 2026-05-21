package com.example.demo.controller;

import com.example.demo.model.Student;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/students")
public class MainController {

    private List<Student> students = new ArrayList<>();
    private int nextId = 1;

    @GetMapping
    public String showStudents(@RequestParam(required = false) String keyword, Model model) {
        List<Student> result = students;
        if (keyword != null && !keyword.isEmpty()) {
            result = students.stream()
                    .filter(s -> s.getName().toLowerCase().contains(keyword.toLowerCase()) || 
                                 s.getEmail().toLowerCase().contains(keyword.toLowerCase()) || 
                                 String.valueOf(s.getId()).equals(keyword))
                    .collect(Collectors.toList());
        }
        model.addAttribute("students", result);
        model.addAttribute("keyword", keyword);
        return "students";
    }

    @GetMapping("/{id}")
    public String viewStudent(@PathVariable int id, Model model) {
        Student student = students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("student", student);
        return "student-details";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable int id, Model model) {
        Student studentToEdit = students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("student", studentToEdit);
        return "add-student"; 
    }

    @PostMapping("/add")
    public String saveStudent(@Valid @ModelAttribute Student student, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "add-student";
        }
        if (student.getId() == 0) {
            student.setId(nextId++);
            students.add(student);
        } else {
            students.removeIf(s -> s.getId() == student.getId());
            students.add(student);
        }
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        students.removeIf(s -> s.getId() == id);
        return "redirect:/students";
    }
}