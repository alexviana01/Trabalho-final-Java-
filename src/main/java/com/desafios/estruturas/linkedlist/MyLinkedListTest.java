// src/main/java/com/desafios/estruturas/linkedlist/MyLinkedListTest.java
package com.desafios.estruturas.linkedlist;

public class MyLinkedListTest {
    public static void runTests() {
        System.out.println("\n--- Testes da Minha Lista Encadeada (MyLinkedList) ---");
        MyLinkedList list = new MyLinkedList();

        System.out.println("Lista vazia? " + list.isEmpty()); // true
        System.out.println("Tamanho da lista: " + list.size()); // 0

        list.push(new Node(10)); // [10]
        list.push(new Node(20)); // [10 -> 20]
        list.push(new Node(30)); // [10 -> 20 -> 30]
        list.printList();

        System.out.println("Elemento no índice 1: " + list.elementAt(1).data); // 20

        list.insert(0, new Node(5)); // [5 -> 10 -> 20 -> 30]
        list.printList();

        list.insert(2, new Node(15)); // [5 -> 10 -> 15 -> 20 -> 30]
        list.printList();

        list.insert(list.size(), new Node(35)); // [5 -> 10 -> 15 -> 20 -> 30 -> 35]
        list.printList();

        try {
            list.insert(10, new Node(99)); // Deve lançar exceção
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro esperado ao tentar inserir em índice inválido: " + e.getMessage());
        }

        System.out.println("Removendo do final: " + list.pop().data); // 35 (Lista: [5 -> 10 -> 15 -> 20 -> 30])
        list.printList();

        list.remove(0); // Remove 5 (Lista: [10 -> 15 -> 20 -> 30])
        list.printList();

        list.remove(2); // Remove 20 (Lista: [10 -> 15 -> 30])
        list.printList();

        System.out.println("Tamanho da lista: " + list.size()); // 3
        System.out.println("Elemento no índice 1: " + list.elementAt(1).data); // 15

        try {
            list.remove(5); // Deve lançar exceção
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro esperado ao tentar remover de índice inválido: " + e.getMessage());
        }

        while (!list.isEmpty()) {
            list.pop();
        }
        System.out.println("Lista vazia? " + list.isEmpty()); // true
        list.printList();

        try {
            list.pop(); // Deve lançar exceção
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado ao tentar remover de lista vazia: " + e.getMessage());
        }

        try {
            list.elementAt(0); // Deve lançar exceção
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro esperado ao tentar acessar elemento de lista vazia: " + e.getMessage());
        }
    }
}