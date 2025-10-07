package com.example.studentmanagement.Service;

import com.example.studentmanagement.model.Student;
import java.util.List;

public interface StuddentService {
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student saveStudent(Student student);
    void deleteStudent(Long id);
}
