package com.bootcamp.subject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/subjects")
@PreAuthorize("hasAnyRole('COOR', 'ADMIN')")
public class SubjectController {

    private final SubjectService subjectService;

    @Autowired
    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping
    public Page<Subject> getSubjects(@PageableDefault(size = 4, page = 0) Pageable pageable){
        return subjectService.getAllSubjects(pageable);
    }

    @GetMapping("{subjectId}")
    public Subject getSubject(@PathVariable("id") Long subjectId){
        return subjectService.getSubject(subjectId);
    }

    @PostMapping
    public ResponseEntity<Long> createSubject(@RequestBody Subject s){
        Long subjectId = subjectService.createSubject(s);
        return new ResponseEntity<>(subjectId, HttpStatus.CREATED);
    }

    @DeleteMapping("{subjectId}")
    public ResponseEntity<?> deleteSubject(@PathVariable("id") Long subjectId){
        subjectService.deleteSubject(subjectId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{subjectId}")
    public Subject updateSubject(@PathVariable("id") Long subjectId, @RequestBody Subject xUpdate){
        return subjectService.updateSubject(subjectId, xUpdate);
    }
}
