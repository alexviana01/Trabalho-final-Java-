// src/main/java/com/memelandia/user/model/User.java
package com.memelandia.user.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime; // Certifique-se de que esta importação existe

@Entity
@Table(name = "users")
@Data // Gera getters, setters, toString, equals e hashCode
@NoArgsConstructor // Construtor sem argumentos
@AllArgsConstructor // Construtor com todos os argumentos
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private LocalDateTime registrationDate; // Campo para a data de cadastro

    // Lombok irá gerar getName(), getEmail(), etc., devido ao @Data.
    // Se o Lombok não estiver funcionando, você teria que adicionar manualmente:
    // public String getName() { return this.name; }
    // public void setName(String name) { this.name = name; }
    // public String getEmail() { return this.email; }
    // public void setEmail(String email) { this.email = email; }
    // public LocalDateTime getRegistrationDate() { return this.registrationDate; }
    // public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
}