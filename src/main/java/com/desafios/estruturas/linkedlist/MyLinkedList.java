// src/main/java/com/desafios/estruturas/linkedlist/MyLinkedList.java
package com.desafios.estruturas.linkedlist;

/**
 * Implementação de uma estrutura de dados de Lista Encadeada
 * que aceita somente inteiros.
 * Não utiliza a classe LinkedList da linguagem Java.
 */
public class MyLinkedList {
    private Node head; // Referência para o primeiro nó da lista
    private Node tail; // Referência para o último nó da lista
    private int size;  // Número atual de elementos na lista

    /**
     * Construtor para criar uma nova lista encadeada vazia.
     */
    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Adiciona o nó ao fim da lista.
     * @param newNode O nó a ser adicionado.
     * @throws IllegalArgumentException se o nó fornecido for nulo.
     */
    public void push(Node newNode) {
        if (newNode == null) {
            throw new IllegalArgumentException("Não é possível adicionar um nó nulo.");
        }
        if (head == null) { // Lista vazia
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
        System.out.println("Pushed: " + newNode.data);
    }

    /**
     * Remove o nó no fim da lista e retorna o mesmo.
     * @return O nó removido do fim da lista.
     * @throws IllegalStateException se a lista estiver vazia.
     */
    public Node pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Lista vazia! Não é possível remover elementos.");
        }
        Node removedNode;
        if (head == tail) { // Apenas um elemento na lista
            removedNode = head;
            head = null;
            tail = null;
        } else {
            Node current = head;
            while (current.next != tail) { // Percorre até o penúltimo nó
                current = current.next;
            }
            removedNode = tail;
            current.next = null;
            tail = current;
        }
        size--;
        System.out.println("Popped: " + removedNode.data);
        return removedNode;
    }

    /**
     * Adiciona um nó na posição da lista indicada via parâmetro.
     * @param index O índice onde o nó deve ser inserido (0-based).
     * @param newNode O nó a ser inserido.
     * @throws IndexOutOfBoundsException se o índice for inválido.
     * @throws IllegalArgumentException se o nó fornecido for nulo.
     */
    public void insert(int index, Node newNode) {
        if (newNode == null) {
            throw new IllegalArgumentException("Não é possível inserir um nó nulo.");
        }
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index + ", Tamanho: " + size);
        }

        if (index == 0) { // Inserir no início
            newNode.next = head;
            head = newNode;
            if (tail == null) { // Se a lista estava vazia
                tail = newNode;
            }
        } else if (index == size) { // Inserir no final (igual ao push)
            push(newNode);
            size--; // push já incrementa, então decrementa para compensar
        } else { // Inserir no meio
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
        System.out.println("Inserted: " + newNode.data + " at index " + index);
    }

    /**
     * Remove um nó na posição da lista indicada via parâmetro.
     * @param index O índice do nó a ser removido (0-based).
     * @throws IndexOutOfBoundsException se o índice for inválido.
     * @throws IllegalStateException se a lista estiver vazia.
     */
    public void remove(int index) {
        if (isEmpty()) {
            throw new IllegalStateException("Lista vazia! Não é possível remover elementos.");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index + ", Tamanho: " + size);
        }

        Node removedNode;
        if (index == 0) { // Remover do início
            removedNode = head;
            head = head.next;
            if (head == null) { // Se a lista ficou vazia
                tail = null;
            }
        } else { // Remover do meio ou do fim
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            removedNode = current.next;
            current.next = removedNode.next;
            if (removedNode == tail) { // Se removeu o último elemento
                tail = current;
            }
        }
        size--;
        System.out.println("Removed: " + removedNode.data + " from index " + index);
    }

    /**
     * Retorna o elemento (Nó) que está no índice da lista indicado via parâmetro.
     * @param index O índice do elemento a ser retornado (0-based).
     * @return O nó no índice especificado.
     * @throws IndexOutOfBoundsException se o índice for inválido.
     */
    public Node elementAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index + ", Tamanho: " + size);
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    /**
     * Retorna o tamanho da lista.
     * @return O número de elementos na lista.
     */
    public int size() {
        return size;
    }

    /**
     * Retorna true se a lista estiver vazia, false caso contrário.
     * @return true se a lista estiver vazia.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Retorna uma representação em texto da lista.
     */
    public void printList() {
        if (isEmpty()) {
            System.out.println("Lista Encadeada: [Vazia]");
            return;
        }
        System.out.print("Lista Encadeada: [");
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println("] (Size: " + size + ")");
    }
}