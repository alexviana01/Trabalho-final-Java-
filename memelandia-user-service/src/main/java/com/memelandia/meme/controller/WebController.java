// memelandia-meme-service/src/main/java/com/memelandia/meme/controller/WebController.java
package com.memelandia.meme.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate; // Para consumir outras APIs

@Controller
public class WebController {

    // Exemplo de como consumir a API de usuários
    private final RestTemplate restTemplate = new RestTemplate();
    private static final String USER_SERVICE_URL = "http://localhost:8081/api/users"; // URL do User Service

    @GetMapping("/")
    public String home(Model model) {
        // No futuro, você pode buscar dados dos microsserviços aqui
        // Ex: List<User> users = restTemplate.getForObject(USER_SERVICE_URL, List.class);
        // model.addAttribute("users", users);
        model.addAttribute("appName", "Memelandia");
        return "index"; // Renderiza src/main/resources/templates/index.html
    }

    @GetMapping("/memes")
    public String memesPage(Model model) {
        // Aqui você buscaria os memes do seu próprio serviço de meme
        // List<Meme> memes = memeService.getAllMemes();
        // model.addAttribute("memes", memes);
        return "memes"; // Renderiza src/main/resources/templates/memes.html
    }

    // Outros endpoints para categorias, usuários, etc.
}