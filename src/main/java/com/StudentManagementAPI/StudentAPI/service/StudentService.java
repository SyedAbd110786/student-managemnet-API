package com.StudentManagementAPI.StudentAPI.service;

import com.StudentManagementAPI.StudentAPI.dto.AddStudentRequestDto;
import com.StudentManagementAPI.StudentAPI.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllstudents();

    StudentDto getStudentById(long id);
    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(long id);

    StudentDto updateStudent(long id, AddStudentRequestDto addStudentRequestDto);


    StudentDto updatePartialStudent(long id, Map<String, Object> updates);
}
