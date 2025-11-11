package com.h2.validators;

import com.h2.dto.ErrorResponse;
import com.h2.entity.Student;
import com.h2.entity.TransactionDetails;
import org.springframework.stereotype.Component;

@Component
public class Validators {

    public boolean validateStudent(Student student) {
        boolean validStudent = false;
        if(null != student){
            validStudent = true;
        }else if(!student.getName().isBlank() || !student.getName().isEmpty() || null != student.getName()){
            validStudent = true;
        }
        return validStudent;
    }

    public ErrorResponse getErrorResponse(int errorCode, String errorMessage) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setErrorCode(errorCode);
        errorResponse.setErrorString(errorMessage);

        return errorResponse;
    }

    public boolean validateId(Long id) {
        boolean validId = false;
        if(id != 0L){
            validId = true;
        }
        return validId;
    }

    public boolean validateTransaction(TransactionDetails transactionDetails) {
        boolean validTransaction = false;
        if(null != transactionDetails){
            validTransaction = true;
        }else if(transactionDetails.getStudentId() !=0 && transactionDetails.getFeesAmount() != 0){
            validTransaction =true;
        }

        return validTransaction;
    }
}
