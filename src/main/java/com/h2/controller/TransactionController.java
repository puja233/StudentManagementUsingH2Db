package com.h2.controller;

import com.h2.entity.Student;
import com.h2.entity.TransactionDetails;
import com.h2.service.TransactionDetailsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transaction")
@Tag(name = "Student Fees Management Api", description = "Api`s related to Student Fees Management")
public class TransactionController {

    @Autowired
    private TransactionDetailsService transactionDetailsService;


    @Operation(summary = "View receipt by ID", description = "Retrieve a transaction's details using their ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Transaction found",
                    content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "Transaction not found",
                    content = @Content(schema = @Schema()))
    })
    @GetMapping("/viewReceipt/{id}")
    public ResponseEntity<Object> viewReceiptForStudent(@PathVariable Long id){
        return transactionDetailsService.findById(id);
    }

    @Operation(summary = "Collect Fees", description = "Add/Create a new Transaction")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Transaction created successfully",
            content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                    content = @Content(schema = @Schema()))
    })
    @PostMapping("/collectFees")
    public ResponseEntity<Object> addStudent(@RequestBody TransactionDetails transactionDetails){
        return transactionDetailsService.save(transactionDetails);
    }
}
