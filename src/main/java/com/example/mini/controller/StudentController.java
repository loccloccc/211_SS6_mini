package com.example.mini.controller;


import com.example.mini.model.entity.Student;
import com.example.mini.model.response.ApiDataResponse;
import com.example.mini.service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {
    private final IStudentService studentService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Student>>> getAllStudents(){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy dữ liệu thành công",
                studentService.getAllStudents(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> getStudentById(@PathVariable Long id){
        if (studentService.getStudentById(id) == null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Lấy dữ liệu theo " + id + " thất bại",
                    studentService.getStudentById(id),
                    HttpStatus.NOT_FOUND
            ),HttpStatus.NOT_FOUND);
        }else {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Lấy dữ liệu thành công",
                    studentService.getStudentById(id),
                    HttpStatus.OK
            ),HttpStatus.OK);
        }
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Student>> saveStudent(@RequestBody Student student){
        if (student.getFullName() == null || student.getEmail() == null || student.getGpa() == null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Thêm thất bại",
                    null,
                    HttpStatus.BAD_REQUEST
            ),HttpStatus.BAD_REQUEST);
        }else {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Thêm thành công",
                    studentService.insertStudent(student),
                    HttpStatus.CREATED
            ),HttpStatus.CREATED);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> updateStudent(@PathVariable Long id, @RequestBody Student student){
        if (studentService.getStudentById(id) == null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "id : " + id + " không tồn tại",
                    studentService.getStudentById(id),
                    HttpStatus.NOT_FOUND
            ),HttpStatus.NOT_FOUND);
        }else {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật thành công",
                    studentService.putStudent(id,student),
                    HttpStatus.OK
            ),HttpStatus.OK);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> patchStudent(@PathVariable Long id, @RequestBody Student student){
        if (studentService.getStudentById(id) == null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "id : " + id + " không tồn tại",
                    studentService.getStudentById(id),
                    HttpStatus.NOT_FOUND
            ),HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật thành công",
                    studentService.patchStudent(id,student),
                    HttpStatus.OK
            ),HttpStatus.OK);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> deleteStudent(@PathVariable Long id){
        if (studentService.getStudentById(id) == null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "id : " + id + " không tồn tại",
                    studentService.getStudentById(id),
                    HttpStatus.NOT_FOUND
            ),HttpStatus.NOT_FOUND);
        }else {
            studentService.deleteStudentById(id);
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Xóa thành công",
                    null,
                    HttpStatus.NO_CONTENT
            ),HttpStatus.NO_CONTENT);
        }
    }
}
