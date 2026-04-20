package com.sgic.assignmentproject.service.impl;

import com.sgic.assignmentproject.entity.Student;
import com.sgic.assignmentproject.entity.StudentProfile;
import com.sgic.assignmentproject.repository.StudentProfileRepository;
import com.sgic.assignmentproject.repository.StudentRepository;
import com.sgic.assignmentproject.service.StudentProfileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final StudentRepository studentRepository;

    public StudentProfileServiceImpl(StudentProfileRepository studentProfileRepository, StudentRepository studentRepository) {
        this.studentProfileRepository = studentProfileRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentProfile createProfile(StudentProfile studentProfile) {
        if (studentProfile.getStudent() != null && studentProfile.getStudent().getId() != null) {
            Long studentId = studentProfile.getStudent().getId();
            Student student = studentRepository.findById(studentId).orElseThrow();
            studentProfile.setStudent(student);
        }
        return studentProfileRepository.save(studentProfile);
    }

    @Override
    public List<StudentProfile> getAllProfiles() {
        return studentProfileRepository.findAll();
    }

    @Override
    public StudentProfile updateStudentProfile(Long id, StudentProfile studentProfile) {
        StudentProfile existStudentProfile = studentProfileRepository.findById(id).orElseThrow();
        existStudentProfile.setBio(studentProfile.getBio());
        existStudentProfile.setAddress(studentProfile.getAddress());
        return studentProfileRepository.save(existStudentProfile);
    }

    @Override
    @Transactional
    public String deleteStudentProfile(Long id) {
        StudentProfile existStudentProfile = studentProfileRepository.findById(id).orElseThrow();
        Student student = existStudentProfile.getStudent();
        if (student != null) {
            student.setStudentProfile(null);
            studentRepository.save(student);
        }
        studentProfileRepository.delete(existStudentProfile);
        return "Student profile Deleted Successfully !";
    }
}
