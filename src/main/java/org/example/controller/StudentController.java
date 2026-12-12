package org.example.controller;

import org.example.entity.Student;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("restControllerBean") // @RestController = @Controller + @RequestBody
@RequestMapping("/students")
public class StudentController
{
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    // http://localhost:8081/students/createStudent
    @PostMapping("/createStudent")
    public ResponseEntity<Student> createStudent(@RequestBody Student studentReq)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(studentReq));
    }

    // http://localhost:8081/students/getStudentById/1
    // @PathVariable("id") use it for Long bcoz 1 --> 1L so issue will come.
    @GetMapping("/getStudentById/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("id") Long id)
    {
        Student studentResponse = studentService.getStudentById(id);
        if(studentResponse == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        return ResponseEntity.status(HttpStatus.OK).body(studentResponse);
    }

    // http://localhost:8081/students/getAllStudents
    @GetMapping("getAllStudents")
    public ResponseEntity<List<Student>> getAllStudents()
    {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudent());
    }
}