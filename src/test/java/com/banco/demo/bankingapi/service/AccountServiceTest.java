package com.banco.demo.bankingapi.service;

import com.banco.demo.bankingapi.dto.TransferRequest;
import com.banco.demo.bankingapi.entity.Account;
import com.banco.demo.bankingapi.exception.BusinessException;
import com.banco.demo.bankingapi.repository.AccountRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Pruebas unitarias del AccountService
 * - NO usa base de datos real
 * - Usa Mockito para simular el Repository
 */
class AccountServiceTest {

  
    @Test
    void getAccount_shouldThrow_whenAccountNotFound() {

        // Creamos un repository falso (mock)
        AccountRepository repo = Mockito.mock(AccountRepository.class);

        // Simulamos el comportamiento del repo:
        // cuando se busque la cuenta "999", no se encuentra nada
        Mockito.when(repo.findByAccountNumber("999"))
                .thenReturn(Optional.empty());

        // Creamos el service usando el repo falso
        AccountService service = new AccountService(repo);

        // Verificamos que al llamar al método,
        // se lance la excepción de negocio esperada
        Assertions.assertThrows(
                BusinessException.class,
                () -> service.getAccount("999")
        );
    }

    /**
     * Caso: transferencia con saldo insuficiente
     * Resultado esperado: BusinessException
     */
    @Test
    void transfer_shouldThrow_whenInsufficientBalance() {

        // Creamos el repository falso
        AccountRepository repo = Mockito.mock(AccountRepository.class);

        // Creamos cuentas de prueba
        Account from = new Account("123", new BigDecimal("50")); 
        Account to = new Account("456", new BigDecimal("0"));

        Mockito.when(repo.findByAccountNumber("123"))
                .thenReturn(Optional.of(from));
        Mockito.when(repo.findByAccountNumber("456"))
                .thenReturn(Optional.of(to));

        AccountService service = new AccountService(repo);

        TransferRequest request = new TransferRequest();
        request.setFromAccount("123");
        request.setToAccount("456");
        request.setAmount(new BigDecimal("100"));

        Assertions.assertThrows(
                BusinessException.class,
                () -> service.transfer(request)
        );

        Mockito.verify(repo, Mockito.never()).save(Mockito.any());
    }

    /**
     * Caso FELIZ: transferencia correcta
     * Resultado esperado:
     * - No lanza excepción
     * - Se guardan ambas cuentas
     */
    @Test
    void transfer_shouldWork_whenBalanceIsEnough() {

        // 1Repository falso
        AccountRepository repo = Mockito.mock(AccountRepository.class);

        // Cuentas con saldo suficiente
        Account from = new Account("123", new BigDecimal("500"));
        Account to = new Account("456", new BigDecimal("100"));

        // Simulación de búsqueda
        Mockito.when(repo.findByAccountNumber("123"))
                .thenReturn(Optional.of(from));
        Mockito.when(repo.findByAccountNumber("456"))
                .thenReturn(Optional.of(to));

        // 4Service
        AccountService service = new AccountService(repo);

        // Request válido
        TransferRequest request = new TransferRequest();
        request.setFromAccount("123");
        request.setToAccount("456");
        request.setAmount(new BigDecimal("200"));

        // Ejecutamos el método (NO debe fallar)
        service.transfer(request);

        // Verificamos que se llamaron los saves
        Mockito.verify(repo).save(from);
        Mockito.verify(repo).save(to);

        // Validamos saldos finales
        Assertions.assertEquals(new BigDecimal("300"), from.getBalance());
        Assertions.assertEquals(new BigDecimal("300"), to.getBalance());
    }
}
