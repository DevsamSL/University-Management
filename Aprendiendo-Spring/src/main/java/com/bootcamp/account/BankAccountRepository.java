package com.bootcamp.account;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {

    boolean existsByAccountNumber(Long number);

    boolean existsByAccountNumberAndIdIsNot(Long number, Long id);
}
