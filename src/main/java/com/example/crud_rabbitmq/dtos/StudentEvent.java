package com.example.crud_rabbitmq.dtos;

import com.example.crud_rabbitmq.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentEvent {
    private String action; //Create, update, delete
    private Long studentId;
    private Student studentData;
}
