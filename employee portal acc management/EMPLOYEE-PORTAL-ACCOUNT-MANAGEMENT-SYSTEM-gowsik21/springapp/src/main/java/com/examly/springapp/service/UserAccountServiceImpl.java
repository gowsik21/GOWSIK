package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    @Autowired
    private UserAccountRepo userRepo;

    @Override
    public UserAccount save(UserAccount user) {
        return userRepo.save(user);
    }

    @Override
    public UserAccount getById(Long id) {
        return userRepo.findById(id).orElseThrow();
    }
}
