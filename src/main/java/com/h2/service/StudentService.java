package com.h2.service;

import com.h2.entity.Student;
import com.h2.repository.StudentRepository;
import com.h2.validators.Validators;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private Validators validators;

    public ResponseEntity<Object> save(Student student) {
        ResponseEntity<Object> response;
        if(validators.validateStudent(student)){
            try {
                response = new ResponseEntity<>(studentRepository.save(student), HttpStatus.CREATED);
            }catch (Exception e){
                response = new ResponseEntity<>(validators.getErrorResponse(100,"Error Occurred while saving data"), HttpStatus.BAD_REQUEST);
            }
        }else{
            response = new ResponseEntity<>(validators.getErrorResponse(100, "Invalid input"), HttpStatus.BAD_REQUEST);
        }
        return response;
    }

    public ResponseEntity<Object> findById(Long id) {
        ResponseEntity<Object> response;
        if(validators.validateId(id)){
            response = new ResponseEntity<>(studentRepository.findById(id), HttpStatus.OK);
        }else{
            response = new ResponseEntity<>(validators.getErrorResponse(100, "User not Found"), HttpStatus.NOT_FOUND);
        }
        return response;
    }
}
