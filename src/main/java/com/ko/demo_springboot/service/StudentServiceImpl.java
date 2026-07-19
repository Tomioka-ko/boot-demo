package com.ko.demo_springboot.service;


import com.ko.demo_springboot.converter.StudentConverter;
import com.ko.demo_springboot.dao.Student;
import com.ko.demo_springboot.dao.StudentRepository;
import com.ko.demo_springboot.dto.StudentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {


    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentDTO getStudentById(long id) {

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

    @Override
    public void deleteStudentById(long id) {
        studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("id: " + id + " doesn't exist!"));
        studentRepository.deleteById(id);
    }

    @Override
    @Transactional
    public StudentDTO updateStudentById(long id, String name, String email) {
        Student studentInDB = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("id:" + id + "doesn't exist!"));

        if (StringUtils.hasLength(name) && !studentInDB.getName().equals(name)) {
            studentInDB.setName(name);
        }
        if (StringUtils.hasLength(email) && !studentInDB.getEmail().equals(email)) {
            studentInDB.setEmail(email);
        }
        Student student = studentRepository.save(studentInDB);
        return StudentConverter.convertStudentToDto(student);
    }

    @Override
    public List<StudentDTO> getStudentsByAges(int maxAge, int minAge) {
        List<Student> studentList = studentRepository.findByAgeBetween(minAge, maxAge);
        if (CollectionUtils.isEmpty(studentList)) {
            return List.of();
        }

        return studentList.stream().map(StudentConverter::convertStudentToDto).collect(Collectors.toList());
    }

}
