package com.example.aopDemo.service;

import com.example.aopDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public Student createStudent(Student student){
        System.out.println("Student saved");

//        throw new RuntimeException("Some error happened");

        return student;
    }

    public String dummyMethod(String s){
        System.out.println("dummyMethod called");
        return s;
    }
}
