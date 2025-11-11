package com.h2.controller;

import com.h2.entity.Student;
import com.h2.service.StudentService;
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
@RequestMapping("/api/student")
@Tag(name = "Student Management Api", description = "Api`s related to Student management")
public class StudentController {

    @Autowired
    private StudentService studentService;



    @Operation(summary = "Create Student", description = "Add/Create a new Student")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Student created successfully",
            content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                    content = @Content(schema = @Schema()))
    })
    @PostMapping("/addStudent")
    public ResponseEntity<Object> addStudent(@RequestBody Student student){
        return studentService.save(student);

    }

    @Operation(summary = "Get student by ID", description = "Retrieve a student's details using their ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Student found",
                    content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "Student not found",
                    content = @Content(schema = @Schema()))
    })
    @GetMapping("/getStudentDetailsbyId/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id) {
        return studentService.findById(id);
    }
}
