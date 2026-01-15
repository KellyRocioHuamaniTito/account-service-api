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

    /**
     * Caso: buscar cuenta que NO existe
     * Resultado esperado: lanza BusinessException
     */
    @Test
    void getAccount_shouldThrow_whenAccountNotFound() {

        // 1️⃣ Creamos un repository falso (mock)
        AccountRepository repo = Mockito.mock(AccountRepository.class);

        // 2️⃣ Simulamos el comportamiento del repo:
        // cuando se busque la cuenta "999", no se encuentra nada
        Mockito.when(repo.findByAccountNumber("999"))
                .thenReturn(Optional.empty());

        // 3️⃣ Creamos el service usando el repo falso
        AccountService service = new AccountService(repo);

        // 4️⃣ Verificamos que al llamar al método,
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

        // 1️⃣ Creamos el repository falso
        AccountRepository repo = Mockito.mock(AccountRepository.class);

        // 2️⃣ Creamos cuentas de prueba
        Account from = new Account("123", new BigDecimal("50")); // poco saldo
        Account to = new Account("456", new BigDecimal("0"));

        // 3️⃣ Simulamos búsquedas en el repo
        Mockito.when(repo.findByAccountNumber("123"))
                .thenReturn(Optional.of(from));
        Mockito.when(repo.findByAccountNumber("456"))
                .thenReturn(Optional.of(to));

        // 4️⃣ Creamos el service
        AccountService service = new AccountService(repo);

        // 5️⃣ Creamos el request de transferencia
        TransferRequest request = new TransferRequest();
        request.setFromAccount("123");
        request.setToAccount("456");
        request.setAmount(new BigDecimal("100")); // mayor al saldo

        // 6️⃣ Verificamos que se lance excepción
        Assertions.assertThrows(
                BusinessException.class,
                () -> service.transfer(request)
        );

        // 7️⃣ Verificamos que NO se haya guardado nada en BD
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

        // 1️⃣ Repository falso
        AccountRepository repo = Mockito.mock(AccountRepository.class);

        // 2️⃣ Cuentas con saldo suficiente
        Account from = new Account("123", new BigDecimal("500"));
        Account to = new Account("456", new BigDecimal("100"));

        // 3️⃣ Simulación de búsqueda
        Mockito.when(repo.findByAccountNumber("123"))
                .thenReturn(Optional.of(from));
        Mockito.when(repo.findByAccountNumber("456"))
                .thenReturn(Optional.of(to));

        // 4️⃣ Service
        AccountService service = new AccountService(repo);

        // 5️⃣ Request válido
        TransferRequest request = new TransferRequest();
        request.setFromAccount("123");
        request.setToAccount("456");
        request.setAmount(new BigDecimal("200"));

        // 6️⃣ Ejecutamos el método (NO debe fallar)
        service.transfer(request);

        // 7️⃣ Verificamos que se llamaron los saves
        Mockito.verify(repo).save(from);
        Mockito.verify(repo).save(to);

        // 8️⃣ Validamos saldos finales
        Assertions.assertEquals(new BigDecimal("300"), from.getBalance());
        Assertions.assertEquals(new BigDecimal("300"), to.getBalance());
    }
}
