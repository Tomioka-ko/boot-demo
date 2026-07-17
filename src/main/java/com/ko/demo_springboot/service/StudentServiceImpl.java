package com.ko.demo_springboot.service;


import com.ko.demo_springboot.converter.StudentConverter;
import com.ko.demo_springboot.dao.Student;
import com.ko.demo_springboot.dao.StudentRepository;
import com.ko.demo_springboot.dto.StudentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {


    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentDTO findStudentById(long id) {

        Student student = studentRepository.findById(id).orElseThrow(RuntimeException::new);

        return StudentConverter.convertStudentToDto(student);

    }

    @Override
    public Long addNewStudent(StudentDTO studentDTO) {
        //check email if only or not
        List<Student> studentList = studentRepository.findByEmail(studentDTO.getEmail());
        if (!CollectionUtils.isEmpty(studentList)) {
            throw new IllegalStateException("email" + studentDTO.getEmail() + "has been taken!");
        }

        Student student = studentRepository.save(StudentConverter.convertStudentDTOtoStudent(studentDTO));
        return student.getId();
    }
}
