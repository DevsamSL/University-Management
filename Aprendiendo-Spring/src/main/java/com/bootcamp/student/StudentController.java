package com.bootcamp.student;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/v1/students")
@PreAuthorize("hasAnyRole('COOR', 'ADMIN')")
public class StudentController {

    private static final Logger LOGGER = LoggerFactory.getLogger(StudentController.class);
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('LIBRA', 'COOR', 'ADMIN')")
    public List<Student> getAllStudents(
            @RequestParam(value = "firstName", required = false) String firstName,
            @RequestParam(value = "lastName", required = false) String lastName
    ){
        if (firstName != null || lastName != null){
            return studentService.getStudentsByFirstNameOrLastName(firstName, lastName);
        }
        return studentService.getAllStudents();
    }

    @GetMapping("/paged")
    @PreAuthorize("hasAnyRole('LIBRA', 'COOR', 'ADMIN')")
    public Page<Student> getAllStudents(@PageableDefault(size = 4, page = 0)Pageable pageable){
        return studentService.findAllStudents(pageable);
    }

    @GetMapping("{id}")
    @PreAuthorize("hasAnyRole('LIBRA', 'COOR', 'ADMIN')")
    public Student getStudent(@PathVariable("id") Long id){
        return studentService.getStudent(id);
    }

    @PostMapping
    public ResponseEntity<Long> createStudent(@RequestBody Student s){
        Long studentId = studentService.createStudent(s);
        return new ResponseEntity<>(studentId, HttpStatus.CREATED);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable("id") Long studentId){
        studentService.deleteStudent(studentId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{id}")
    public Student updateStudent(@PathVariable("id") Long id, @RequestBody Student xUpdate){
        return studentService.updateStudent(id, xUpdate);
    }

    @PutMapping("{studentId}/books/{bookId}")
    @PreAuthorize("hasAnyRole('LIBRA', 'ADMIN')")
    public Student addBookToStudent(@PathVariable Long studentId, @PathVariable Long bookId){
        return studentService.addBookToStudent(studentId, bookId);
    }

    @PutMapping("{studentId}/subjects/{subjectId}")
    public Student addSubjectToStudent(@PathVariable Long studentId, @PathVariable Long subjectId){
        return studentService.addSubjectToStudent(studentId, subjectId);
    }

    @PutMapping("{studentId}/accounts/{bankAccountId}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public Student addBankAccountToStudent(@PathVariable Long studentId, @PathVariable Long bankAccountId){
        return studentService.addBankAccountToStudent(studentId, bankAccountId);
    }
}
