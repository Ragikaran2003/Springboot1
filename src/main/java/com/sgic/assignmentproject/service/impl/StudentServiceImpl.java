package com.sgic.assignmentproject.service.impl;

import com.sgic.assignmentproject.entity.Student;
import com.sgic.assignmentproject.repository.StudentRepository;
import com.sgic.assignmentproject.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);    }

    @Override
    public List<Student> viewAllStudent() {
        return studentRepository.findAll();
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existStudent = studentRepository.findById(id).orElseThrow();
        existStudent.setFirstName(student.getFirstName());
        existStudent.setLastName(student.getLastName());
        existStudent.setUsername(student.getUsername());
        existStudent.setEmail(student.getEmail());
        return studentRepository.save(existStudent);
    }

    @Override
    public String deleteStudent(Long id) {
        Student existStudent = studentRepository.findById(id).orElseThrow();
        studentRepository.delete(existStudent);
        return "Student Deleted Successfully !";
    }

    @Override
    public Student studentGetById(Long id) {
        return studentRepository.findById(id).orElseThrow();
    }
}
