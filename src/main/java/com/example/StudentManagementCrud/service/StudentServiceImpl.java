package com.example.StudentManagementCrud.service;

import com.example.StudentManagementCrud.apiResponse.ApiResponse;
import com.example.StudentManagementCrud.models.StudentModel;
import com.example.StudentManagementCrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{
    private final StudentRepository studentRepository;
    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public ResponseEntity<ApiResponse<List<StudentModel>>> getAllStudents() {
        List<StudentModel> getStudent = studentRepository.findAll();
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Students retrieved",
                getStudent
        ));
    }

    public ResponseEntity<ApiResponse<StudentModel>> createStudent(StudentModel studentModel) {
        StudentModel createdStudent = studentRepository.save(studentModel);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Student created",
                createdStudent
        ));
    }

    public ResponseEntity<ApiResponse<StudentModel>> updateStudent(StudentModel studentModel) {
        StudentModel existingStudent = studentRepository.findById(studentModel.getId()).orElseThrow();
        existingStudent.setFirstName(studentModel.getFirstName());
        existingStudent.setLastName(studentModel.getLastName());
        existingStudent.setGender(studentModel.getGender());
        studentRepository.save(existingStudent);
        ApiResponse<StudentModel> apiResponse = new ApiResponse<>(
                true,
                "Student updated",
                existingStudent
        );
        return ResponseEntity.ok(apiResponse);
    }

    public ResponseEntity<ApiResponse<StudentModel>> deleteStudent(StudentModel studentModel) {
        studentRepository.deleteById(studentModel.getId());
        ApiResponse<StudentModel> apiResponse = new ApiResponse<>(
                true,
                "Student deleted",
                studentModel
        );
        return ResponseEntity.ok(apiResponse);
    }
}
