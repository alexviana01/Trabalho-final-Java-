// src/main/java/com/desafios/estruturas/queue/MyQueueTest.java
package com.desafios.estruturas.queue;

public class MyQueueTest {
    public static void runTests() {
        System.out.println("\n--- Testes da Minha Fila (MyQueue) ---");
        MyQueue queue = new MyQueue(5); // Capacidade 5

        System.out.println("Fila vazia? " + queue.isEmpty()); // true
        System.out.println("Tamanho da fila: " + queue.size()); // 0

        queue.enqueue(10); // Fila: [10]
        queue.enqueue(20); // Fila: [10, 20]
        queue.printQueue();

        System.out.println("Elemento na frente: " + queue.front()); // 10
        System.out.println("Elemento no fim: " + queue.rear()); // 20

        queue.enqueue(30); // Fila: [10, 20, 30]
        queue.printQueue();

        System.out.println("Removendo: " + queue.dequeue()); // 10 (Fila: [20, 30])
        queue.printQueue();

        queue.enqueue(40); // Fila: [20, 30, 40]
        queue.enqueue(50); // Fila: [20, 30, 40, 50]
        queue.printQueue();

        System.out.println("Tamanho da fila: " + queue.size()); // 4

        queue.enqueue(60); // Fila: [20, 30, 40, 50, 60] (Agora o array circular se envolve)
        queue.printQueue();

        System.out.println("Fila cheia? " + (queue.size() == 5)); // true

        try {
            queue.enqueue(70); // Deve lançar exceção
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado ao tentar adicionar à fila cheia: " + e.getMessage());
        }

        System.out.println("Elemento na frente: " + queue.front()); // 20
        System.out.println("Elemento no fim: " + queue.rear()); // 60

        while (!queue.isEmpty()) {
            queue.dequeue();
        }
        System.out.println("Fila vazia? " + queue.isEmpty()); // true
        queue.printQueue();

        try {
            queue.dequeue(); // Deve lançar exceção
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado ao tentar remover de fila vazia: " + e.getMessage());
        }

        try {
            queue.front(); // Deve lançar exceção
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado ao tentar espiar frente de fila vazia: " + e.getMessage());
        }

        try {
            queue.rear(); // Deve lançar exceção
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado ao tentar espiar fim de fila vazia: " + e.getMessage());
        }
    }
}