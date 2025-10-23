// src/main/java/com/memelandia/user/repository/UserRepository.java
package com.memelandia.user.repository;

import com.memelandia.user.model.User; // Importa sua entidade User
import org.springframework.data.jpa.repository.JpaRepository; // Importa JpaRepository
import org.springframework.stereotype.Repository; // Importa @Repository

@Repository // Marca esta interface como um componente de repositório Spring
public interface UserRepository extends JpaRepository<User, Long> {
    // Ao estender JpaRepository, você ganha automaticamente os métodos:
    // findAll(), findById(), save(), deleteById(), existsById(), etc.
    // O primeiro tipo <User> é a entidade que este repositório gerencia.
    // O segundo tipo <Long> é o tipo da chave primária da entidade (o 'id' do User).
}