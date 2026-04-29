package com.xxl.rpc.sample.api;

import com.xxl.rpc.sample.api.dto.Student;

import java.util.List;

public interface StudentService {
    //public Student getStudent(Long id, String name);
    public Student getById(Long id);
    boolean add(Student student);
    List<Student> list();
}
