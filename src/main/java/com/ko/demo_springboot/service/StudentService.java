package com.ko.demo_springboot.service;

import com.ko.demo_springboot.dto.StudentDTO;

public interface StudentService {

    StudentDTO findStudentById(long id);

    Long addNewStudent(StudentDTO studentDTO);
}
