
package com.example.bankingtask.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bankingtask.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByEmail(String email);
}
