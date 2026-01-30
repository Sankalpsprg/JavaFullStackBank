package com.horizon.bank.service;

import com.horizon.bank.entity.Account;
import com.horizon.bank.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {

    @Autowired
    private AccountRepository repository;

    @Transactional
    public String transferMoney(String fromAcc, String toAcc, Double amount) {

        Account sender = repository.findByAccountNumber(fromAcc);
        Account receiver = repository.findByAccountNumber(toAcc);

        if (sender == null) return "Sender Account Not Found!";
        if (receiver == null) return "Receiver Account Not Found!";

        if (sender.getBalance() < amount) {
            return "Insufficient Funds!";
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        repository.save(sender);
        repository.save(receiver);

        return "Transfer Successful!";
    }
}
