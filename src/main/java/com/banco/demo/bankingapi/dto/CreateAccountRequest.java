package com.banco.demo.bankingapi.dto; // Paquete DTO (objetos para request/response)

import javax.validation.constraints.NotBlank; // Valida que no sea vacío
import javax.validation.constraints.NotNull; // Valida que no sea null
import javax.validation.constraints.PositiveOrZero; // Valida >= 0
import java.math.BigDecimal; // Tipo seguro para dinero

public class CreateAccountRequest {

    @NotBlank // No permite null ni ""
    private String accountNumber; // Número de cuenta del request

    @NotNull // No permite null
    @PositiveOrZero // Debe ser 0 o mayor
    private BigDecimal initialBalance; // Saldo inicial

    public String getAccountNumber() {
        // Getter
        return accountNumber;
    }

    public BigDecimal getInitialBalance() {
        // Getter
        return initialBalance;
    }
}
