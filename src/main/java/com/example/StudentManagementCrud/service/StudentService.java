package com.example.StudentManagementCrud.service;

import com.example.StudentManagementCrud.apiResponse.ApiResponse;
import com.example.StudentManagementCrud.models.StudentModel;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {
    public ResponseEntity<ApiResponse<List<StudentModel>>> getAllStudents();
    public ResponseEntity<ApiResponse<StudentModel>> createStudent(StudentModel studentModel);
    public ResponseEntity<ApiResponse<StudentModel>> updateStudent(StudentModel studentModel);
    public ResponseEntity<ApiResponse<StudentModel>> deleteStudent(StudentModel studentModel);
}
