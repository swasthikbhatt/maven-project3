package org.example.repository;

import org.example.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StudentRepository
{
    private Map<Long, Student> studentsDB;

    public StudentRepository()
    {
        this.studentsDB = new HashMap<>();
    }

    public Student save(Student studentReq)
    {
        studentsDB.put(studentReq.getId(), studentReq);
        return studentReq;
    }

    public Student findById(Long id)
    {
        return studentsDB.get(id);
    }

    public List<Student> findAll()
    {
        return new ArrayList<>(studentsDB.values());
    }
}