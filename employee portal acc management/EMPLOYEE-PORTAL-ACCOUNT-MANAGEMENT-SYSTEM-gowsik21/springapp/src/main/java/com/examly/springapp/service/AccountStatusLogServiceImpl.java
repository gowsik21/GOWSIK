package com.examly.springapp.service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {

    @Autowired
    private AccountStatusLogRepo repo;

    @Override
    public AccountStatusLog save(AccountStatusLog log) {
        return repo.save(log);
    }
}
