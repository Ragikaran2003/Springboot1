package com.sgic.assignmentproject.service;

import com.sgic.assignmentproject.entity.Student;
import com.sgic.assignmentproject.entity.StudentProfile;

import java.util.List;

public interface StudentService {

    Student createStudent(Student student);
    List<Student> viewAllStudent();
    Student updateStudent(Long id, Student student);
    String deleteStudent(Long id);
    Student studentGetById(Long id);
}
