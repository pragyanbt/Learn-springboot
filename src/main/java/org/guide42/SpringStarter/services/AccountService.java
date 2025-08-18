package org.guide42.SpringStarter.services;

import org.guide42.SpringStarter.models.Account;
import org.guide42.SpringStarter.repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;

    public Account save(Account account) {
        return accountRepository.save(account); 
    }
    
}

