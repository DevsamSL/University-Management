package com.bootcamp.student;

import com.bootcamp.account.BankAccount;
import com.bootcamp.account.BankAccountRepository;
import com.bootcamp.book.Book;
import com.bootcamp.subject.Subject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @Column(name = "student_id")
    @SequenceGenerator(
            sequenceName = "student_sequence",
            name = "student_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "student_sequence"
    )
    private Long id;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "firstName", column = @Column(name = "first_name")),
            @AttributeOverride(name = "lastName", column = @Column(name = "last_name")),
            @AttributeOverride(name = "middleName", column = @Column(name = "middle_name")),
            @AttributeOverride(name = "secondSurname", column = @Column(name = "second_surname"))
    })
    private Name name;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(
            name = "account_id",
            referencedColumnName = "account_id",
            unique = true
    )
    private BankAccount account;

    @JsonIgnore
    @OneToMany(mappedBy = "student")
    private List<Book> books = new ArrayList<>();

    @ManyToMany(
            cascade = CascadeType.ALL
    )
    @JoinTable(
            name = "enrollment",
            joinColumns = @JoinColumn(
                    name = "student_id",
                    referencedColumnName = "student_id"
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "subject_id",
                    referencedColumnName = "subject_id"
            )
    )
    private List<Subject> subjects = new ArrayList<>();

    public Student(){

    }

    public Student(Long id, Name name, LocalDate birthDate, String email, BankAccount account, List<Book> books, List<Subject> subjects){
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.account = account;
        this.books = books;
        this.subjects = subjects;
    }

    public Name getName(){
        return name;
    }

    public void setName(Name name){
        this.name = name;
    }

    public List<Subject> getSubjects(){
        return subjects;
    }

    public void addSubject(Subject subject){
        if(!subjects.contains(subject)){
            subjects.add(subject);
        }
    }

    public void removeSubject(Subject subject){
        subjects.remove(subject);
    }

    public List<Book> getBooks(){
        return books;
    }

    public void addBook(Book book){
        if(!books.contains(book)){
            books.add(book);
            book.setStudent(this);
        }
    }

    public void removeBook(Book book){
        books.remove(book);
        book.setStudent(null);
    }

    public Long getAccount(){
        return account != null ? account.getId() : null;
    }

    public void setAccount(BankAccount account){
        this.account = account;
    }

    public void setBirthDate(LocalDate birthDate){
        this.birthDate = birthDate;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public Long getId(){
        return id;
    }

    public LocalDate getBirthDate(){
        return birthDate;
    }

    public String getEmail(){
        return email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id) && Objects.equals(name, student.name) && Objects.equals(birthDate, student.birthDate) && Objects.equals(email, student.email) && Objects.equals(account, student.account) && Objects.equals(books, student.books) && Objects.equals(subjects, student.subjects);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, birthDate, email, account, books, subjects);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name=" + name +
                ", birthDate=" + birthDate +
                ", email='" + email + '\'' +
                ", account=" + account +
                ", books=" + books +
                ", subjects=" + subjects +
                '}';
    }
}
