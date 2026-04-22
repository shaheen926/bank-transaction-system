package com.example.bank.service;

import com.example.bank.model.Account;
import com.example.bank.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account create(Account account) {
        return repo.save(account);
    }

    public Account getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    /**
     * TRANSACTION METHOD
     */
    @Transactional
    public void transferMoney(int from, int to, double amount) {

        Account sender = repo.findById(from)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Account receiver = repo.findById(to)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Deduct from sender
        sender.setBalance(sender.getBalance() - amount);
        repo.save(sender);

        // SIMULATE FAILURE (for rollback testing)
        if (amount > 10000) {
            throw new RuntimeException("Transfer amount too high - rollback triggered");
        }

        // Add to receiver
        receiver.setBalance(receiver.getBalance() + amount);
        repo.save(receiver);
    }
}