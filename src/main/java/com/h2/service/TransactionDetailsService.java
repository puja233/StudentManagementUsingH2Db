package com.h2.service;

import com.h2.entity.TransactionDetails;
import com.h2.repository.TransactionDetailsRepository;
import com.h2.validators.Validators;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class TransactionDetailsService {

    @Autowired
    private TransactionDetailsRepository transactionDetailsRepository;

    @Autowired
    private Validators validators;

    public ResponseEntity<Object> findById(Long id) {
        ResponseEntity<Object> response;
        if(validators.validateId(id)){
            response = new ResponseEntity<>(transactionDetailsRepository.findById(id), HttpStatus.OK);
        }else{
            response = new ResponseEntity<>(validators.getErrorResponse(100, "User not Found"), HttpStatus.NOT_FOUND);
        }
        return response;
    }

    public ResponseEntity<Object> save(TransactionDetails transactionDetails) {
        ResponseEntity<Object> response;
        if(validators.validateTransaction(transactionDetails)){
            try {
                response = new ResponseEntity<>(transactionDetailsRepository.save(transactionDetails), HttpStatus.CREATED);
            }catch (Exception e){
                response = new ResponseEntity<>(validators.getErrorResponse(100,"Error Occurred while saving data"), HttpStatus.BAD_REQUEST);
            }
        }else{
            response = new ResponseEntity<>(validators.getErrorResponse(100, "Invalid input"), HttpStatus.BAD_REQUEST);
        }
        return response;
    }
}
