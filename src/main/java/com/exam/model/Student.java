package com.exam.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public class Student {
    private Long id; // Tự động tăng, không hiển thị trên form

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên phải từ 5 đến 100 ký tự")
    @Pattern(regexp = "^[^0-9]+$", message = "Họ tên không được chứa số") // Regex cấm số
    private String fullName;

    @NotBlank(message = "Mã học sinh không được để trống")
    @Size(min = 8, max = 12, message = "Mã học sinh phải từ 8 đến 12 ký tự")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Mã học sinh chỉ gồm chữ và số") // Regex chữ và số
    private String studentCode;

    @NotNull(message = "Ngày sinh không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate; // Xử lý logic 6-25 tuổi sẽ nằm ở Controller

    @NotBlank(message = "Lớp không được để trống")
    @Size(min = 3, max = 20, message = "Tên lớp phải từ 3 đến 20 ký tự")
    private String className;

    @NotNull(message = "Điểm trung bình không được để trống")
    @Min(value = 0, message = "Điểm trung bình tối thiểu là 0.0")
    @Max(value = 10, message = "Điểm trung bình tối đa là 10.0")
    private Double averageScore;

    @Size(max = 200, message = "Địa chỉ tối đa 200 ký tự")
    private String address;

    public Student() {}

    // Getters và Setters
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getFullName() { return fullName; } public void setFullName(String fullName) { this.fullName = fullName; }
    public String getStudentCode() { return studentCode; } public void setStudentCode(String studentCode) { this.studentCode = studentCode; }
    public LocalDate getBirthDate() { return birthDate; } public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getClassName() { return className; } public void setClassName(String className) { this.className = className; }
    public Double getAverageScore() { return averageScore; } public void setAverageScore(Double averageScore) { this.averageScore = averageScore; }
    public String getAddress() { return address; } public void setAddress(String address) { this.address = address; }
}