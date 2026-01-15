/*
 La clase Account es una ENTIDAD JPA.
 Representa una cuenta bancaria del sistema.
 Hibernate la convertirá automáticamente en una tabla de base de datos.
*/
package com.banco.demo.bankingapi.entity;
// Paquete "entity": aquí van las clases que representan tablas de la base de datos

import javax.annotation.Generated;
import javax.persistence.*;
// Importa las anotaciones JPA que permiten mapear la clase a la base de datos

import java.math.BigDecimal;
// Importa BigDecimal, que se usa para manejar dinero de forma segura

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
// @Entity indica que esta clase será mapeada a una tabla de la base de datos
// Hibernate detecta esta anotación y crea la tabla automáticamente
public class Account {

    @Id
    // @Id indica que este atributo es la clave primaria de la tabla

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // @GeneratedValue indica que el valor del ID se genera automáticamente
    // IDENTITY significa que la base de datos se encarga de asignar el valor
    private Long id;
    // Identificador único de la cuenta (Primary Key)

    @Column(unique = true)
    // @Column define una columna en la tabla
    // unique = true evita que existan dos cuentas con el mismo número
    private String accountNumber;
    // Número de cuenta bancaria

    private BigDecimal balance;
    // Saldo de la cuenta
    // Se usa BigDecimal porque es seguro y preciso para operaciones financieras

    // Constructor vacío
    public Account() {
        // JPA/Hibernate necesita este constructor para crear objetos automáticamente
    }

    // Constructor con parámetros
    public Account(String accountNumber, BigDecimal balance) {
        // Se usa cuando se crea una cuenta desde el código
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
}
