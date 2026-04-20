package com.sgic.assignmentproject.service;

import com.sgic.assignmentproject.entity.StudentProfile;

import java.util.List;


public interface StudentProfileService {

    StudentProfile createProfile(StudentProfile studentProfile);
    List<StudentProfile> getAllProfiles();
    StudentProfile updateStudentProfile(Long id, StudentProfile studentProfile);
    String deleteStudentProfile(Long id);
}
