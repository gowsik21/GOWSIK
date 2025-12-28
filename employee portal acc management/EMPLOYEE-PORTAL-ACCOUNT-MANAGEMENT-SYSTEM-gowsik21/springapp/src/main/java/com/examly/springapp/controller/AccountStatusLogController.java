package com.examly.springapp.controller;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accountStatusLogs")
public class AccountStatusLogController {

    @Autowired
    private AccountStatusLogRepo repo;

    @PostMapping
    public ResponseEntity<AccountStatusLog> add(@RequestBody AccountStatusLog log) {
        return new ResponseEntity<>(repo.save(log), HttpStatus.CREATED);
    }
}
