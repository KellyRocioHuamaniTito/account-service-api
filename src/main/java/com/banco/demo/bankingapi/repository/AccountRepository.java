package com.banco.demo.bankingapi.repository; // Paquete repository (acceso a datos)

import com.banco.demo.bankingapi.entity.Account; // Importa la entidad Account
import org.springframework.data.jpa.repository.JpaRepository; // Repositorio JPA
import java.util.Optional; // Optional para manejar null sin NPE


/*El método save() no está definido en mi repository porque lo heredo de JpaRepository. Spring Data JPA genera 
automáticamente la implementación usando Hibernate, lo que me permite persistir entidades sin escribir SQL. 

JpaRepository
   ├── save()
   ├── findById()
   ├── findAll()
   ├── delete()
   └── ...
*/
/* 
<acción>By<CampoDeLaEntidad>
findBy → acción (buscar)

AccountNumber → atributo EXACTO de la entidad Account
findByAccountNumber
existsByAccountNumber
deleteByAccountNumber
findByBalanceGreaterThan
findByAccountNumberAndBalance

*/
public interface AccountRepository extends JpaRepository<Account, Long> {
    // Método para buscar una cuenta por número de cuenta
    Optional<Account> findByAccountNumber(String accountNumber);
}
