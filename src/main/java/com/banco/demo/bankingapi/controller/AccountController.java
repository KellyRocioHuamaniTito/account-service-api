package com.banco.demo.bankingapi.controller; 
// "Paquete" donde vive esta clase. Es como su carpeta lógica.

import com.banco.demo.bankingapi.dto.CreateAccountRequest; 
// Importa el DTO que se usa cuando se crea una cuenta (viene de dto/CreateAccountRequest.java)

import com.banco.demo.bankingapi.dto.TransferRequest; 
// Importa el DTO que se usa para transferencias (viene de dto/TransferRequest.java)

import com.banco.demo.bankingapi.entity.Account; 
// Importa la entidad Account (viene de entity/Account.java) que representa una tabla en BD

import com.banco.demo.bankingapi.service.AccountService; 
// Importa el servicio donde está la lógica (viene de service/AccountService.java)

import org.springframework.web.bind.annotation.*; 
// Importa anotaciones de Spring para controllers: @RestController, @GetMapping, etc.

import org.springframework.http.ResponseEntity; 
// Importa ResponseEntity para devolver respuestas HTTP más controladas (código + body)

import javax.validation.Valid; 
// Importa @Valid para que Spring valide los DTOs según sus anotaciones (@NotBlank, etc.)

@RestController 
// Le dice a Spring: esta clase es un controlador REST (recibe requests y responde JSON)
@RequestMapping("/api/v1/accounts") 
// Ruta base para todos los endpoints de este controller
public class AccountController {

    private final AccountService service; 
    // Guardamos el AccountService para poder usar la lógica del negocio.
    // Esto llama a service/AccountService.java

    // Constructor (inyección por constructor)
    public AccountController(AccountService service) {
        // Spring crea el controller y le "inyecta" el service automáticamente
        this.service = service; 
        // Asignamos el service recibido a nuestra variable
    }

    // ==========================
    // ENDPOINT: CREAR CUENTA
    // ==========================

    @PostMapping 
    // Este método responde a: POST /api/v1/accounts
    public Account create(@Valid @RequestBody CreateAccountRequest request) {
        // @RequestBody: convierte el JSON a CreateAccountRequest
        // @Valid: valida las reglas del DTO (por ejemplo @NotBlank)

        return service.createAccount(
                request.getAccountNumber(), 
                // Toma el número de cuenta del DTO

                request.getInitialBalance()
                // Toma el saldo inicial del DTO
        );
        // Aquí se llama a: service/AccountService.java -> createAccount(...)
        // Luego, el service suele usar repository/AccountRepository.java para guardar en BD
    }

    // ==========================
    // ENDPOINT: BUSCAR CUENTA
    // ==========================

    @GetMapping("/{accountNumber}") 
    // Este método responde a: GET /api/v1/accounts/{accountNumber}
    // Ejemplo: GET /api/v1/accounts/123456
    public Account get(@PathVariable String accountNumber) {
        // @PathVariable: toma el valor "123456" desde la URL

        return service.getAccount(accountNumber);
        // Aquí se llama a: service/AccountService.java -> getAccount(accountNumber)
        // Luego, el service usa repository/AccountRepository.java para buscar en BD
    }

    // ==========================
    // ENDPOINT: TRANSFERENCIA
    // ==========================

    @PostMapping("/transfer") 
    // Este método responde a: POST /api/v1/accounts/transfer
    public ResponseEntity<String> transfer(@Valid @RequestBody TransferRequest request) {
        // @RequestBody: convierte el JSON a TransferRequest
        // @Valid: valida las reglas del DTO (@NotBlank, @Positive, etc.)

        service.transfer(request);
        // Aquí se llama a: service/AccountService.java -> transfer(request)
        // Ese método normalmente:
        // 1) busca cuentas en repository/AccountRepository.java
        // 2) valida saldo
        // 3) actualiza balances
        // 4) guarda cambios en BD

        return ResponseEntity.ok("Transferencia realizada correctamente");
        // Devuelve HTTP 200 + el mensaje en el body
    }
}