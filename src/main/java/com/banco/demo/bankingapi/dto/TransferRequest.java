package com.banco.demo.bankingapi.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive; 
import java.math.BigDecimal; 
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferRequest {

    @NotBlank
    private String fromAccount; 

    @NotBlank 
    private String toAccount; 

    @NotNull 
    @Positive 
    private BigDecimal amount;

}
