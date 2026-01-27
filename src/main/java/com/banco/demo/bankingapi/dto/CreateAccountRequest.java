package com.banco.demo.bankingapi.dto; 

import javax.validation.constraints.NotBlank; 
import javax.validation.constraints.NotNull; 
import javax.validation.constraints.PositiveOrZero; 
import java.math.BigDecimal; 

public class CreateAccountRequest {

    @NotBlank 
    private String accountNumber; 

    @NotNull 
    @PositiveOrZero 
    private BigDecimal initialBalance; 

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getInitialBalance() {
        return initialBalance;
    }
}
