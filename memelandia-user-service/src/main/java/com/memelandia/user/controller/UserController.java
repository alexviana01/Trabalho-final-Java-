// src/main/java/com/memelandia/user/controller/UserController.java
package com.memelandia.user.controller;

import com.memelandia.user.model.User;
import com.memelandia.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime; // <-- ADICIONE ESTA IMPORTAÇÃO QUE ESTAVA FALTANDO
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll(); // Método do JpaRepository
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userRepository.findById(id); // Método do JpaRepository
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        // Define a data de registro automaticamente ao criar um novo usuário
        user.setRegistrationDate(LocalDateTime.now()); // Usando LocalDateTime.now()
        return userRepository.save(user); // Método do JpaRepository
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        Optional<User> userOptional = userRepository.findById(id); // Método do JpaRepository

        if (userOptional.isPresent()) {
            User existingUser = userOptional.get();
            existingUser.setName(userDetails.getName()); // Usando getName() do objeto User
            existingUser.setEmail(userDetails.getEmail()); // Usando getEmail() do objeto User
            // Você pode querer atualizar a data de registro aqui também, ou criar um campo 'updatedDate'
            // existingUser.setRegistrationDate(LocalDateTime.now()); // Exemplo: atualizar data de registro
            User updatedUser = userRepository.save(existingUser); // Método do JpaRepository
            return ResponseEntity.ok(updatedUser);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        if (userRepository.existsById(id)) { // Método do JpaRepository
            userRepository.deleteById(id); // Método do JpaRepository
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}