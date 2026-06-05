package com.bootcamp.student;

import com.bootcamp.account.BankAccount;
import com.bootcamp.account.BankAccountRepository;
import com.bootcamp.book.Book;
import com.bootcamp.book.BookRepository;
import com.bootcamp.subject.Subject;
import com.bootcamp.subject.SubjectRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;

@Transactional
@Service
public class StudentService {

    private static final Logger LOGGER = LoggerFactory.getLogger(StudentService.class);
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;
    private final SubjectRepository subjectRepository;
    private final BankAccountRepository bankAccountRepository;


    @Autowired
    public StudentService(StudentRepository studentRepository, BookRepository bookRepository, SubjectRepository subjectRepository, BankAccountRepository bankAccountRepository){
        this.studentRepository = studentRepository;
        this.bookRepository = bookRepository;
        this.subjectRepository = subjectRepository;
        this.bankAccountRepository = bankAccountRepository;
    }

    @Transactional(readOnly = true)
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<Student> findAllStudents(Pageable pageable){
        return studentRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Student getStudent(Long id){
        return studentRepository.findById(id)
                .orElseThrow(()-> new NoSuchElementException("The student with id: " + id + " was not found."));
    }

    @Transactional(readOnly = true)
    public List<Student> getStudentsByFirstNameOrLastName(String firstName, String lastName){
        return studentRepository.findByName_FirstNameOrName_LastName(firstName, lastName);
    }

    public Long createStudent(Student s){
        LOGGER.info("Creating student {} ", s);
        if (isValidEmail(s.getEmail())){
            LOGGER.warn("This email: {} it is not valid.", s.getEmail());
            throw new IllegalArgumentException("This email: " + s.getEmail() + " it is not valid.");
        }
        boolean emailExists = studentRepository.existsByEmail(s.getEmail());
        if (emailExists){
            LOGGER.warn("The student with email: {} already exists.", s.getEmail());
            throw new IllegalArgumentException("The student with email: " + s.getEmail() + " already exists.");
        }
        Long id = studentRepository.save(s).getId();
        LOGGER.info("The student with id: {} was successfully saved.", id);
        return id;
    }

    public void deleteStudent(Long studentId){
        boolean studentExists = studentRepository.existsById(studentId);
        if (!studentExists){
            throw new NoSuchElementException("The student with: " + studentId + " does not exist.");
        }
        studentRepository.deleteById(studentId);
    }

    public Student updateStudent(Long id, Student studentToUpdate){
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("The student with: " + id + " does not exist."));
        Name name = new Name();
        name.setFirstName(studentToUpdate.getName().getFirstName());
        name.setMiddleName(studentToUpdate.getName().getMiddleName());
        name.setLastName(studentToUpdate.getName().getLastName());
        name.setSecondSurname(studentToUpdate.getName().getSecondSurname());
        existingStudent.setName(name);
        existingStudent.setBirthDate(studentToUpdate.getBirthDate());
        boolean emailExists = studentRepository.existsByEmailAndIdIsNot(studentToUpdate.getEmail(), existingStudent.getId());
        if (emailExists){
            throw new IllegalArgumentException("The student with email: " + studentToUpdate.getEmail() + " already exists.");
        }
        if (isValidEmail(studentToUpdate.getEmail())){
            throw  new IllegalArgumentException("This email: " + studentToUpdate.getEmail() + " it is not valid.");
        }
        existingStudent.setEmail(studentToUpdate.getEmail());
        return existingStudent;
    }

    private boolean isValidEmail(String email){
        return !Pattern.compile(
                "[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$",
                Pattern.CASE_INSENSITIVE
        ).asPredicate().test(email);
    }

    public Student addBookToStudent(Long studentId, Long bookId){
        Student existingStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new NoSuchElementException("The student with id: " + studentId + " does not exist."));
        Book existingBook = bookRepository.findById(bookId)
                .orElseThrow(() -> new NoSuchElementException("The book with id: " + bookId + " does not exist."));
        existingBook.setStudent(existingStudent);
        return existingStudent;
    }

    public Student addSubjectToStudent(Long studentId, Long subjectId){
        Student existingStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new NoSuchElementException("The student with id: " + studentId + " does not exist."));
        Subject existingSubject = subjectRepository.findById(subjectId)
                        .orElseThrow(() -> new NoSuchElementException("The subject with id: " + subjectId + " does not exist."));
        existingStudent.addSubject(existingSubject);
        return existingStudent;
    }

    public Student addBankAccountToStudent(Long studentId, Long bankAccountId){
        Student existingStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new NoSuchElementException("The student with id: " + studentId + " does not exist."));
        BankAccount existingBankAccount = bankAccountRepository.findById(bankAccountId)
                .orElseThrow(() -> new NoSuchElementException("The bank account with id: " + bankAccountId + " does not exist."));
        existingStudent.setAccount(existingBankAccount);
        return existingStudent;
    }
}
