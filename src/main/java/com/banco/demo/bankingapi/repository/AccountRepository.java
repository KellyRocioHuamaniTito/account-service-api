package com.banco.demo.bankingapi.repository; 

import com.banco.demo.bankingapi.entity.Account; 
import org.springframework.data.jpa.repository.JpaRepository; 
import java.util.Optional; 


/*El método save() no está definido en el repository porque se hereda de JpaRepository. Spring Data JPA genera 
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
    Optional<Account> findByAccountNumber(String accountNumber);
}
