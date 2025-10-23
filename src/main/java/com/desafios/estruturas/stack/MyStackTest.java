// src/main/java/com/desafios/estruturas/stack/MyStackTest.java
package com.desafios.estruturas.stack;

public class MyStackTest {
    public static void runTests() {
        System.out.println("\n--- Testes da Minha Pilha (MyStack) ---");
        MyStack stack = new MyStack(5); // Capacidade 5

        System.out.println("Pilha vazia? " + stack.isEmpty()); // true
        System.out.println("Tamanho da pilha: " + stack.size()); // 0

        stack.push(10); // Pilha: [10]
        stack.push(20); // Pilha: [10, 20]
        stack.printStack();

        System.out.println("Elemento no topo: " + stack.top()); // 20
        stack.push(30); // Pilha: [10, 20, 30]
        stack.printStack();

        System.out.println("Removendo: " + stack.pop()); // 30 (Pilha: [10, 20])
        stack.printStack();

        stack.push(40); // Pilha: [10, 20, 40]
        stack.push(50); // Pilha: [10, 20, 40, 50]
        stack.push(60); // Pilha: [10, 20, 40, 50, 60]
        stack.printStack();

        System.out.println("Pilha cheia? " + (stack.size() == 5)); // true

        try {
            stack.push(70); // Deve lançar exceção
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado ao tentar adicionar à pilha cheia: " + e.getMessage());
        }

        System.out.println("Elemento no topo: " + stack.top()); // 60

        while (!stack.isEmpty()) {
            stack.pop();
        }
        System.out.println("Pilha vazia? " + stack.isEmpty()); // true
        stack.printStack();

        try {
            stack.pop(); // Deve lançar exceção
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado ao tentar remover de pilha vazia: " + e.getMessage());
        }

        try {
            stack.top(); // Deve lançar exceção
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado ao tentar espiar pilha vazia: " + e.getMessage());
        }
    }
}