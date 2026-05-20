package com.example.mini.service.Impl;

import com.example.mini.model.entity.Student;
import com.example.mini.repository.IStudentRepository;
import com.example.mini.service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements IStudentService {
    private final IStudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.getStudentById(id);
    }

    @Override
    public Student insertStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student putStudent(Long id, Student student) {
        Student putStudent = studentRepository.getStudentById(id);
        if (putStudent != null) {
            putStudent.setFullName(student.getFullName());
            putStudent.setEmail(student.getEmail());
            putStudent.setGpa(student.getGpa());
            return studentRepository.save(putStudent);
        }
        return null;
    }

    @Override
    public Student patchStudent(Long id, Student student) {
        Student putStudent = studentRepository.getStudentById(id);
        if (putStudent != null) {
            if(student.getFullName() != null) {
                putStudent.setFullName(student.getFullName());
            }
            if(student.getEmail() != null) {
                putStudent.setEmail(student.getEmail());
            }
            if(student.getGpa() != null) {
                putStudent.setGpa(student.getGpa());
            }
            return studentRepository.save(putStudent);
        }
        return null;
    }

    @Override
    public void deleteStudentById(Long id) {
        studentRepository.deleteById(id);
    }
}
