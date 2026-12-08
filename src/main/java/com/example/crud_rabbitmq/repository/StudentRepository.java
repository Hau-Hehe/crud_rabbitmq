package com.example.crud_rabbitmq.repository;

import com.example.crud_rabbitmq.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {
}
