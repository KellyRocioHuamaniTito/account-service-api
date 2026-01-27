package com.banco.demo.bankingapi.entity;
import javax.annotation.Generated;
import javax.persistence.*;
import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Account {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    // unique = true evita que existan dos cuentas con el mismo número
    private String accountNumber;

    private BigDecimal balance;
    // Se usa BigDecimal porque es seguro y preciso para operaciones financieras

    public Account() {
    }

    public Account(String accountNumber, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
}
