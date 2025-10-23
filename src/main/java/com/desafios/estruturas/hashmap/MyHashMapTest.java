// src/main/java/com/desafios/estruturas/hashmap/MyHashMapTest.java
package com.desafios.estruturas.hashmap;

public class MyHashMapTest {
    public static void runTests() {
        System.out.println("\n--- Testes do Meu Mapa de Hash (MyHashMap) ---");
        MyHashMap map = new MyHashMap();

        System.out.println("Mapa vazio? " + map.isEmpty()); // true
        System.out.println("Tamanho do mapa: " + map.size()); // 0

        map.put(1, 100);
        map.put(11, 110); // Colisão com 1 (1 % 10 = 1, 11 % 10 = 1)
        map.put(21, 210); // Colisão com 1 e 11 (21 % 10 = 1)
        map.printHashMap(); // Bucket 1: {21=210} -> {11=110} -> {1=100}

        map.put(2, 200);
        map.put(12, 120); // Colisão com 2 (2 % 10 = 2, 12 % 10 = 2)
        map.put(3, 300);
        map.printHashMap();

        System.out.println("Valor da chave 1: " + map.get(1));    // 100
        System.out.println("Valor da chave 11: " + map.get(11));  // 110
        System.out.println("Valor da chave 21: " + map.get(21));  // 210
        System.out.println("Valor da chave 2: " + map.get(2));    // 200
        System.out.println("Valor da chave 12: " + map.get(12));  // 120
        System.out.println("Valor da chave 3: " + map.get(3));    // 300
        System.out.println("Valor da chave 5: " + map.get(5));    // null

        map.put(1, 101); // Atualiza o valor da chave 1
        System.out.println("Novo valor da chave 1: " + map.get(1)); // 101
        map.printHashMap();

        System.out.println("Tamanho do mapa: " + map.size()); // 6

        try {
            map.delete(12); // Remove 120
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        map.printHashMap();
        System.out.println("Tamanho do mapa: " + map.size()); // 5

        try {
            map.delete(21); // Remove 210
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        map.printHashMap();
        System.out.println("Tamanho do mapa: " + map.size()); // 4

        System.out.println("Valor da chave 12 (após remoção): " + map.get(12)); // null

        try {
            map.delete(99); // Chave inexistente, deve lançar exceção
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado ao tentar remover chave inexistente: " + e.getMessage());
        }

        map.clear();
        map.printHashMap();
        System.out.println("Mapa vazio? " + map.isEmpty()); // true
        System.out.println("Tamanho do mapa: " + map.size()); // 0

        System.out.println("Valor da chave 1 (após clear): " + map.get(1)); // null
    }
}