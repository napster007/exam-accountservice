package com.exam.accountserviced.repository;


import com.exam.accountserviced.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
