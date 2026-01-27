package com.banco.demo.bankingapi.controller;

import com.banco.demo.bankingapi.dto.CreateAccountRequest;
import com.banco.demo.bankingapi.dto.TransferRequest;
import com.banco.demo.bankingapi.entity.Account;
import com.banco.demo.bankingapi.service.AccountService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public Account create(@Valid @RequestBody CreateAccountRequest request) {
        return service.createAccount(
                request.getAccountNumber(),
                request.getInitialBalance());
    }

    @GetMapping("/{accountNumber}")
    public Account get(@PathVariable String accountNumber) {
        return service.getAccount(accountNumber);
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@Valid @RequestBody TransferRequest request) {
        service.transfer(request);
        return ResponseEntity.ok("Transferencia realizada correctamente.");
    }
}