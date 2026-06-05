package com.bootcamp.account;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/accounts")
@PreAuthorize("hasRole('ADMIN')")
public class BankAccountController {

    private final BankAccountService bankAccountService;

    @Autowired
    public BankAccountController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @GetMapping
    public Page<BankAccount> getAllBankAccounts(@PageableDefault(size = 4, page = 0) Pageable pageable){
        return bankAccountService.getAllBankAccounts(pageable);
    }

    @GetMapping("{bankAccountId}")
    public BankAccount getBankAccount(@PathVariable("id") Long bankAccountId){
        return bankAccountService.getBankAccount(bankAccountId);
    }

    @PostMapping
    public ResponseEntity<Long> createBankAccount(@RequestBody BankAccount b){
        Long bankAccountId = bankAccountService.createBankAccount(b);
        return new ResponseEntity<>(bankAccountId, HttpStatus.CREATED);
    }

    @DeleteMapping("{bankAccountId}")
    public ResponseEntity<?> deleteBankAccount(@PathVariable("id") Long bankAccountId){
        bankAccountService.deleteBankAccount(bankAccountId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{bankAccountId}")
    public BankAccount updateBankAccount(@PathVariable("id") Long bankAccountId, @RequestBody BankAccount xUpdate){
        return bankAccountService.updateBankAccount(bankAccountId, xUpdate);
    }
}
