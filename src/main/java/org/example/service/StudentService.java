package org.example.service;

import org.example.entity.Student;
import org.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService
{
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq)
    {
        return studentRepository.save(studentReq);
    }

    public Student getStudentById(Long id)
    {
        return studentRepository.findById(id);
    }

    public List<Student> getAllStudent()
    {
        return studentRepository.findAll();
    }
}