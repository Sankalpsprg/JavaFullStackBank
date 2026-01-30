package com.horizon.bank.controller;

import com.horizon.bank.entity.Account;
import com.horizon.bank.repository.AccountRepository;
import com.horizon.bank.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/bank")
@CrossOrigin(origins = "http://localhost:3000")
public class BankController {

    @Autowired
    private BankService service;

    @Autowired
    private AccountRepository repository;

    @GetMapping("/details/{accNo}")
    public Account getAccountDetails(@PathVariable String accNo) {
        return repository.findByAccountNumber(accNo);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody Map<String, Object> request) {

        String from = (String) request.get("from");
        String to = (String) request.get("to");
        Double amount = Double.valueOf(request.get("amount").toString());

        return service.transferMoney(from, to, amount);
    }
}
