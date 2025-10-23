// src/main/java/com/desafios/estruturas/MainApplication.java
package com.desafios.estruturas;

import com.desafios.estruturas.stack.MyStackTest;
import com.desafios.estruturas.queue.MyQueueTest;
import com.desafios.estruturas.linkedlist.MyLinkedListTest;
import com.desafios.estruturas.hashmap.MyHashMapTest;

public class MainApplication {

    public static void main(String[] args) {
        System.out.println("Iniciando execução dos testes das Estruturas de Dados Personalizadas.");

        // Executar testes da Pilha
        MyStackTest.runTests();

        // Executar testes da Fila
        MyQueueTest.runTests();

        // Executar testes da Lista Encadeada
        MyLinkedListTest.runTests();

        // Executar testes do Mapa de Hash
        MyHashMapTest.runTests();

        System.out.println("\nExecução de todos os testes concluída.");
    }
}