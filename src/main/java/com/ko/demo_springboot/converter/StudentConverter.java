package com.ko.demo_springboot.converter;

import com.ko.demo_springboot.dao.Student;
import com.ko.demo_springboot.dto.StudentDTO;

public class StudentConverter {

    public static StudentDTO convertStudentToDto(Student student){
        StudentDTO studentDTO= new StudentDTO();

        studentDTO.setId(student.getId());
        studentDTO.setName(student.getName());
        studentDTO.setEmail(student.getEmail());
        return studentDTO;
    }

    public static Student convertStudentDTOtoStudent(StudentDTO studentDTO){
        Student student= new Student();

        student.setId(studentDTO.getId());
        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());
        return student;
    }
}
