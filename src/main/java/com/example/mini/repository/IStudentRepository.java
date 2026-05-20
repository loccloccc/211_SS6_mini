package com.example.mini.repository;

import com.example.mini.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface IStudentRepository extends JpaRepository<Student, Long> {
    Student getStudentById(Long id);
}
