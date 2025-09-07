package com.example.StudentManagementCrud.repository;

import com.example.StudentManagementCrud.models.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentModel, Long> {
}
