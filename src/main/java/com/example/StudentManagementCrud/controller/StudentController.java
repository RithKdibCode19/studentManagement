package com.example.StudentManagementCrud.controller;


import com.example.StudentManagementCrud.apiResponse.ApiResponse;
import com.example.StudentManagementCrud.models.StudentModel;
import com.example.StudentManagementCrud.service.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/student/api")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {
    private StudentServiceImpl studentServiceImpl;
    @Autowired
    public StudentController(StudentServiceImpl studentServiceImpl) {
        this.studentServiceImpl = studentServiceImpl;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentModel>>> getStudentList() {
       return studentServiceImpl.getAllStudents();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentModel>> addStudent(@RequestBody StudentModel studentModel) {
        return studentServiceImpl.createStudent(studentModel);
    }

    @PutMapping
    public ResponseEntity<ApiResponse<StudentModel>> updateStudent(@RequestBody StudentModel studentModel) {
        return studentServiceImpl.updateStudent(studentModel);
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<StudentModel>> deleteStudent(@RequestBody StudentModel studentModel) {
        return studentServiceImpl.deleteStudent(studentModel);
    }

}
