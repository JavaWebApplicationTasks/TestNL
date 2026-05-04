package com.exam.repository;

import com.exam.model.Student;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private final List<Student> students = new ArrayList<>();
    private Long idCounter = 1L;

    // Khởi tạo dữ liệu mẫu
    public StudentRepository() {
        Student s1 = new Student(); s1.setId(idCounter++); s1.setFullName("Lê Hữu H"); s1.setStudentCode("HS20240001"); s1.setBirthDate(LocalDate.of(2005, 5, 15)); s1.setClassName("12A1"); s1.setAverageScore(8.5); s1.setAddress("Hà Nội");
        Student s2 = new Student(); s2.setId(idCounter++); s2.setFullName("Trần Văn B"); s2.setStudentCode("HS20240002"); s2.setBirthDate(LocalDate.of(2008, 10, 20)); s2.setClassName("10B2"); s2.setAverageScore(7.0); s2.setAddress("Hải Phòng");
        students.add(s1); students.add(s2);
    }

    public List<Student> findAll() { return students; }

    public Student findById(Long id) {
        return students.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }

    public void save(Student student) {
        if (student.getId() == null) {
            student.setId(idCounter++);
            students.add(student);
        } else {
            Student existing = findById(student.getId());
            if (existing != null) {
                existing.setFullName(student.getFullName());
                existing.setStudentCode(student.getStudentCode());
                existing.setBirthDate(student.getBirthDate());
                existing.setClassName(student.getClassName());
                existing.setAverageScore(student.getAverageScore());
                existing.setAddress(student.getAddress());
            }
        }
    }

    public void delete(Long id) {
        students.removeIf(s -> s.getId().equals(id));
    }
}