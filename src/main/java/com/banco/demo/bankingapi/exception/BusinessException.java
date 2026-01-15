package com.banco.demo.bankingapi.exception;
// Paquete donde se agrupan las excepciones personalizadas del proyecto

/*BusinessException

Sirve para:

Detener la ejecución cuando una regla de negocio falla
Notificar al cliente que ocurrió un error
Devolver un HTTP correcto (400, 404, etc.)
Manejar errores de forma profesional */

public class BusinessException extends RuntimeException {
    // Clase que representa una excepción de negocio
    // Se usa cuando una regla bancaria no se cumple
    // Ejemplo: cuenta no existe, saldo insuficiente, etc.

    public BusinessException(String message) {
        // Constructor que recibe un mensaje de error
        // Este mensaje describe qué regla de negocio falló
        super(message);
        // Llama al constructor de RuntimeException
        // para guardar el mensaje y propagar el error
    }
}