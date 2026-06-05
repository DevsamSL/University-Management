package com.bootcamp.account;

import com.bootcamp.student.Student;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
public class BankAccount {

    @Id
    @Column(name = "account_id")
    @SequenceGenerator(
            sequenceName = "account_sequence",
            name = "account_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "account_sequence"
    )
    private Long id;

    private Long accountNumber;

    private String bank;

    private String accountHolder;

    @JsonIgnore
    @OneToOne(mappedBy = "account")
    private Student student;

    public BankAccount() {
    }

    public BankAccount(Long id, Long accountNumber, String bank, String accountHolder) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.bank = bank;
        this.accountHolder = accountHolder;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Long getId() {
        return id;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(id, that.id) && Objects.equals(accountNumber, that.accountNumber) && Objects.equals(bank, that.bank) && Objects.equals(accountHolder, that.accountHolder);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, accountNumber, bank, accountHolder);
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "id=" + id +
                ", accountNumber=" + accountNumber +
                ", bank='" + bank + '\'' +
                ", accountHolder='" + accountHolder + '\'' +
                '}';
    }
}
