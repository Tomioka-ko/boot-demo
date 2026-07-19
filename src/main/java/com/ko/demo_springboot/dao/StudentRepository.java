package com.ko.demo_springboot.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
    List<Student> findByEmail(String email);// no need sql


    List<Student> findByAgeBetween(int minAge, int maxAge);
}
