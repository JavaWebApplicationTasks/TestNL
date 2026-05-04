package com.exam.controller;

import com.exam.model.Student;
import com.exam.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public String list(@RequestParam(value = "keyword", defaultValue = "") String keyword, Model model) {
        model.addAttribute("students", studentService.searchStudents(keyword));
        model.addAttribute("keyword", keyword);
        return "students/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Student student = studentService.getById(id);
        if (student != null) {
            model.addAttribute("student", student);
            return "students/form";
        }
        return "redirect:/students";
    }

    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student, BindingResult result) {


        if (student.getStudentCode() != null && !student.getStudentCode().isEmpty()) {
            if (studentService.isStudentCodeExists(student.getStudentCode(), student.getId())) {
                result.rejectValue("studentCode", "error.studentCode", "Mã học sinh này đã tồn tại trong hệ thống");
            }
        }


        if (student.getBirthDate() != null) {
            int age = Period.between(student.getBirthDate(), LocalDate.now()).getYears();
            if (age < 6 || age > 25) {
                result.rejectValue("birthDate", "error.birthDate", "Học sinh phải từ 6 đến 25 tuổi (Tuổi hiện tại: " + age + ")");
            }
        }

        if (result.hasErrors()) {
            return "students/form";
        }

        studentService.save(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id) {
        studentService.delete(id);
        return "redirect:/students";
    }
}