package com.example.bank.controller;

import com.example.bank.model.Account;
import com.example.bank.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final AccountService service;

    public BankController(AccountService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Account create(@RequestBody Account account) {
        return service.create(account);
    }

    @GetMapping("/{id}")
    public Account get(@PathVariable int id) {
        return service.getById(id);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam int from,
                           @RequestParam int to,
                           @RequestParam double amount) {

        service.transferMoney(from, to, amount);
        return "Transfer Successful";
    }
}