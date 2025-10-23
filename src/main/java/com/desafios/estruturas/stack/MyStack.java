// src/main/java/com/desafios/estruturas/stack/MyStack.java
package com.desafios.estruturas.stack;

/**
 * Implementação de uma estrutura de dados de Pilha (Stack)
 * que aceita somente inteiros.
 * Não utiliza a classe Stack da linguagem Java.
 */
public class MyStack {
    private int[] elements;
    private int top; // Índice do topo da pilha
    private int capacity; // Capacidade máxima da pilha

    /**
     * Construtor para criar uma nova pilha com uma capacidade específica.
     * @param capacity A capacidade máxima da pilha.
     */
    public MyStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("A capacidade da pilha deve ser maior que zero.");
        }
        this.capacity = capacity;
        this.elements = new int[capacity];
        this.top = -1; // -1 indica que a pilha está vazia
    }

    /**
     * Coloca um inteiro no topo da pilha.
     * @param item O inteiro a ser adicionado.
     * @throws IllegalStateException se a pilha estiver cheia.
     */
    public void push(int item) {
        if (size() == capacity) {
            throw new IllegalStateException("Pilha cheia! Não é possível adicionar mais elementos.");
        }
        elements[++top] = item;
        System.out.println("Pushed: " + item);
    }

    /**
     * Remove o valor do topo da pilha e o retorna ao chamador.
     * @return O inteiro removido do topo da pilha.
     * @throws IllegalStateException se a pilha estiver vazia.
     */
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pilha vazia! Não é possível remover elementos.");
        }
        int removedItem = elements[top--];
        System.out.println("Popped: " + removedItem);
        return removedItem;
    }

    /**
     * Espia o inteiro que está no topo e o retorna sem mexer na pilha.
     * @return O inteiro no topo da pilha.
     * @throws IllegalStateException se a pilha estiver vazia.
     */
    public int top() {
        if (isEmpty()) {
            throw new IllegalStateException("Pilha vazia! Não há elemento no topo.");
        }
        return elements[top];
    }

    /**
     * Retorna true ou false dependendo da pilha estar vazia ou não.
     * @return true se a pilha estiver vazia, false caso contrário.
     */
    public boolean isEmpty() {
        return top == -1;
    }

    /**
     * Retorna um valor inteiro com o número de elementos da pilha.
     * @return O número de elementos na pilha.
     */
    public int size() {
        return top + 1;
    }

    /**
     * Método auxiliar para imprimir o conteúdo da pilha.
     */
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Pilha: [Vazia]");
            return;
        }
        System.out.print("Pilha: [");
        for (int i = 0; i <= top; i++) {
            System.out.print(elements[i]);
            if (i < top) {
                System.out.print(", ");
            }
        }
        System.out.println("] (top=" + top() + ")");
    }
}