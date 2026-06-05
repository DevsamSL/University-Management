package com.bootcamp.subject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.NoSuchElementException;

@Transactional
@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;

    @Autowired
    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Transactional(readOnly = true)
    public Page<Subject> getAllSubjects(Pageable pageable){
        return subjectRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Subject getSubject(Long subjectId){
        return subjectRepository.findById(subjectId)
                .orElseThrow(()-> new NoSuchElementException("The subject with id: " + subjectId + " was not found."));
    }

    public Long createSubject(Subject s){
        boolean subjectExists = subjectRepository.existsByName(s.getName());
        if (subjectExists){
            throw new IllegalArgumentException("This subject: " + s.getId() + " already exists.");
        }
        return subjectRepository.save(s).getId();
    }

    public void deleteSubject(Long subjectId){
        boolean subjectExists = subjectRepository.existsById(subjectId);
        if (!subjectExists){
            throw new NoSuchElementException("The subject with id: " + subjectId + " does not exist.");
        }
        subjectRepository.deleteById(subjectId);
    }

    public Subject updateSubject(Long subjectId, Subject xUpdate){
        Subject existingSubject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new NoSuchElementException("The subject with id: " + subjectId + " does not exist."));
        boolean subjectExists = subjectRepository.existsByNameAndIdIsNot(xUpdate.getName(), subjectId);
        if (subjectExists){
            throw new IllegalArgumentException("The subject : " + xUpdate.getName() + " already exists.");
        }
        existingSubject.setName(xUpdate.getName());
        existingSubject.setCredits(xUpdate.getCredits());
        return existingSubject;
    }
}
