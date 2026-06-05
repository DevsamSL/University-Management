package com.bootcamp.account;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.NoSuchElementException;

@Transactional
@Service
public class BankAccountService {

    private final BankAccountRepository bankAccountRepository;

    @Autowired
    public BankAccountService(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    @Transactional(readOnly = true)
    public Page<BankAccount> getAllBankAccounts(Pageable pageable) {
        return bankAccountRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public BankAccount getBankAccount(Long bankAccountId){
        return bankAccountRepository.findById(bankAccountId)
                .orElseThrow(()-> new NoSuchElementException("The bank account with id: " + bankAccountId + " was not found."));
    }

    public Long createBankAccount(BankAccount b){
        boolean bankAccountExists = bankAccountRepository.existsByAccountNumber(b.getAccountNumber());
        if (bankAccountExists){
            throw new IllegalArgumentException("This bank account: " + b.getAccountNumber() + " already exists.");
        }
        return bankAccountRepository.save(b).getId();
    }

    public void deleteBankAccount(Long bankAccountId){
        boolean bankAccountExists = bankAccountRepository.existsById(bankAccountId);
        if (!bankAccountExists){
            throw new NoSuchElementException("The bank account with id: " + bankAccountId + " does not exist.");
        }
        bankAccountRepository.deleteById(bankAccountId);
    }

    public BankAccount updateBankAccount(Long bankAccountId, BankAccount xUpdate){
        BankAccount existingBankAccount = bankAccountRepository.findById(bankAccountId)
                .orElseThrow(() -> new NoSuchElementException("The bank account with id: " + bankAccountId + " does not exist."));
        boolean bankAccountExists = bankAccountRepository.existsByAccountNumberAndIdIsNot(xUpdate.getAccountNumber(), bankAccountId);
        if (bankAccountExists){
            throw new IllegalArgumentException("This bank account : " + xUpdate.getAccountNumber() + " already exists.");
        }
        existingBankAccount.setAccountNumber(xUpdate.getAccountNumber());
        existingBankAccount.setBank(xUpdate.getBank());
        existingBankAccount.setAccountHolder(xUpdate.getAccountHolder());
        return existingBankAccount;
    }
}
