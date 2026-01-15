package com.banco.demo.bankingapi.dto; // Paquete DTO

import javax.validation.constraints.NotBlank; // No vacío
import javax.validation.constraints.NotNull; // No null
import javax.validation.constraints.Positive; // Debe ser > 0
import java.math.BigDecimal; // Dinero
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferRequest {

    @NotBlank // No vacío
    private String fromAccount; // Cuenta origen

    @NotBlank // No vacío
    private String toAccount; // Cuenta destino

    @NotNull // No null
    @Positive // Mayor que 0
    private BigDecimal amount; // Monto a transferir

}
