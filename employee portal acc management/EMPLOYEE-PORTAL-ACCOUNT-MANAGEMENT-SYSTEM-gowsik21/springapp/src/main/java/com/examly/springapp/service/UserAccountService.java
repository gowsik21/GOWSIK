package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;

public interface UserAccountService {
    UserAccount save(UserAccount user);
    UserAccount getById(Long id);
}
