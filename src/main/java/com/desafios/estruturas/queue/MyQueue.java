// src/main/java/com/desafios/estruturas/queue/MyQueue.java
package com.desafios.estruturas.queue;

/**
 * Implementação de uma estrutura de dados de Fila (FIFO – first in, first out)
 * que aceita somente inteiros. Utiliza um array circular para eficiência.
 * Não utiliza a classe Queue da linguagem Java.
 */
public class MyQueue {
    private int[] elements;
    private int front; // Índice do primeiro elemento
    private int rear;  // Índice do último elemento
    private int size;  // Número atual de elementos na fila
    private int capacity; // Capacidade máxima da fila

    /**
     * Construtor para criar uma nova fila com uma capacidade específica.
     * @param capacity A capacidade máxima da fila.
     */
    public MyQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("A capacidade da fila deve ser maior que zero.");
        }
        this.capacity = capacity;
        this.elements = new int[capacity];
        this.front = 0;
        this.rear = -1; // Indica que a fila está vazia
        this.size = 0;
    }

    /**
     * Adiciona um inteiro à fila.
     * @param item O inteiro a ser adicionado.
     * @throws IllegalStateException se a fila estiver cheia.
     */
    public void enqueue(int item) {
        if (size == capacity) {
            throw new IllegalStateException("Fila cheia! Não é possível adicionar mais elementos.");
        }
        rear = (rear + 1) % capacity; // Move rear e envolve se necessário
        elements[rear] = item;
        size++;
        System.out.println("Enqueued: " + item);
    }

    /**
     * Remove um inteiro da fila e o retorna.
     * @return O inteiro removido da frente da fila.
     * @throws IllegalStateException se a fila estiver vazia.
     */
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila vazia! Não é possível remover elementos.");
        }
        int removedItem = elements[front];
        front = (front + 1) % capacity; // Move front e envolve se necessário
        size--;
        System.out.println("Dequeued: " + removedItem);
        return removedItem;
    }

    /**
     * Retorna o inteiro que está no fim da fila sem removê-lo.
     * @return O inteiro no fim da fila.
     * @throws IllegalStateException se a fila estiver vazia.
     */
    public int rear() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila vazia! Não há elemento no fim.");
        }
        return elements[rear];
    }

    /**
     * Retorna o inteiro que está na frente da fila sem removê-lo.
     * @return O inteiro na frente da fila.
     * @throws IllegalStateException se a fila estiver vazia.
     */
    public int front() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila vazia! Não há elemento na frente.");
        }
        return elements[front];
    }

    /**
     * Retorna true ou false dependendo da fila estar vazia ou não.
     * @return true se a fila estiver vazia, false caso contrário.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Retorna o tamanho da fila.
     * @return O número de elementos na fila.
     */
    public int size() {
        return size;
    }

    /**
     * Método auxiliar para imprimir o conteúdo da fila.
     */
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Fila: [Vazia]");
            return;
        }
        System.out.print("Fila: [");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(elements[index]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("] (front=" + front() + ", rear=" + rear() + ")");
    }
}