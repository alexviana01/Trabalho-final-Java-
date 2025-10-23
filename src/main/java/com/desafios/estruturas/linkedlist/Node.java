// src/main/java/com/desafios/estruturas/linkedlist/Node.java
package com.desafios.estruturas.linkedlist;

/**
 * Representa um nó individual em uma lista encadeada.
 * Contém um valor inteiro e uma referência para o próximo nó.
 */
public class Node {
    public int data;
    public Node next;

    /**
     * Construtor para criar um novo nó com um dado específico.
     * @param data O valor inteiro a ser armazenado no nó.
     */
    public Node(int data) {
        this.data = data;
        this.next = null; // Inicialmente não aponta para nenhum próximo nó
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}