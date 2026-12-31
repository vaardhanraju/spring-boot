package com.studentmanagement.mapper;

import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public StudentResponse toResponse(Student student) {
        StudentResponse response = new StudentResponse();

        response.setId(student.getId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setDateofBirth(student.getDateOfBirth());
        response.setPhoneNumber(student.getPhoneNumber());

        return response;
    }
}
