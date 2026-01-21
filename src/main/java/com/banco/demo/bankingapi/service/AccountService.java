package com.banco.demo.bankingapi.service;

import com.banco.demo.bankingapi.dto.TransferRequest;
import com.banco.demo.bankingapi.entity.Account;
import com.banco.demo.bankingapi.exception.BusinessException;
import com.banco.demo.bankingapi.repository.AccountRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    // Crear cuenta
    public Account createAccount(String accountNumber, BigDecimal initialBalance) {
        log.info("Creando cuenta: accountNumber={}, initialBalance={}", accountNumber, initialBalance);

        Account account = new Account(accountNumber, initialBalance);
        Account saved = repository.save(account);

        log.info("Cuenta creada OK: id={}, accountNumber={}, balance={}", saved.getId(), saved.getAccountNumber(),
                saved.getBalance());
        return saved;
    }

    // Buscar cuenta

    public Account getAccount(String accountNumber) {
        log.info("Buscando cuenta: {}", accountNumber);

        return repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> {
                    log.warn("Cuenta no encontrada: {}", accountNumber);
                    return new BusinessException("Cuenta no encontrada");
                });
    }

    // Transferencia
    @Transactional
    public void transfer(TransferRequest request) {
        log.info("Transfer solicitada: from={}, to={}, amount={}",
                request.getFromAccount(), request.getToAccount(), request.getAmount());

        Account from = repository.findByAccountNumber(request.getFromAccount())
                .orElseThrow(() -> {
                    log.warn("Cuenta origen no existe: {}", request.getFromAccount());
                    return new BusinessException("Cuenta origen no existe");
                });

        Account to = repository.findByAccountNumber(request.getToAccount())
                .orElseThrow(() -> {
                    log.warn("Cuenta destino no existe: {}", request.getToAccount());
                    return new BusinessException("Cuenta destino no existe");
                });

        if (from.getBalance().compareTo(request.getAmount()) < 0) {
            log.warn("Saldo insuficiente: from={}, balance={}, amount={}",
                    from.getAccountNumber(), from.getBalance(), request.getAmount());
            throw new BusinessException("Saldo insuficiente");
        }

        from.setBalance(from.getBalance().subtract(request.getAmount()));
        to.setBalance(to.getBalance().add(request.getAmount()));

        repository.save(from);
        repository.save(to);

        log.info("Transfer OK: from={} newBalance={}, to={} newBalance={}",
                from.getAccountNumber(), from.getBalance(),
                to.getAccountNumber(), to.getBalance());
    }


}
