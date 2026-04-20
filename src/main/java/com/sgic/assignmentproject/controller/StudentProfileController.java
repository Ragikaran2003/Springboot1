package com.sgic.assignmentproject.controller;

import com.sgic.assignmentproject.entity.StudentProfile;
import com.sgic.assignmentproject.service.StudentProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profile")
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    public StudentProfileController(StudentProfileService studentProfileService) {
        this.studentProfileService = studentProfileService;
    }

    @PostMapping
    public StudentProfile createStudentProfile(@RequestBody StudentProfile studentProfile) {
        return studentProfileService.createProfile(studentProfile);
    }

    @GetMapping
    public List<StudentProfile> getAllStudentProfile() {
        return studentProfileService.getAllProfiles();
    }

    @PutMapping("/{id}")
    public StudentProfile updateStudentProfile(@PathVariable Long id, @RequestBody StudentProfile studentProfile) {
        return studentProfileService.updateStudentProfile(id,studentProfile);
    }

    @DeleteMapping("/{id}")
    public String deleteStudentProfile(@PathVariable Long id) {
        return studentProfileService.deleteStudentProfile(id);
    }
}
