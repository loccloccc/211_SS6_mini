package com.example.mini.service;

import com.example.mini.model.entity.Student;

import java.util.List;

public interface IStudentService {
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student insertStudent(Student student);
    Student putStudent(Long id , Student student);
    Student patchStudent(Long id , Student student);
    void deleteStudentById(Long id);
}
