package com.StudentManagementAPI.StudentAPI.repository;

import com.StudentManagementAPI.StudentAPI.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
