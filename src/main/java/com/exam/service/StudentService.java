package com.exam.service;

import com.exam.model.Student;
import com.exam.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;


    public List<Student> searchStudents(String keyword) {
        List<Student> all = repository.findAll();
        if (keyword != null && !keyword.trim().isEmpty()) {
            String kw = keyword.toLowerCase().trim();
            return all.stream()
                    .filter(s -> s.getFullName().toLowerCase().contains(kw) ||
                            s.getStudentCode().toLowerCase().contains(kw))
                    .collect(Collectors.toList());
        }
        return all;
    }


    public boolean isStudentCodeExists(String code, Long excludeId) {
        return repository.findAll().stream().anyMatch(s ->
                s.getStudentCode().equalsIgnoreCase(code) &&
                        (excludeId == null || !s.getId().equals(excludeId))
        );
    }

    public void save(Student student) { repository.save(student); }
    public Student getById(Long id) { return repository.findById(id); }
    public void delete(Long id) { repository.delete(id); }
}