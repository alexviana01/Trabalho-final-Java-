// src/main/java/com/desafios/estruturas/hashmap/Entry.java
package com.desafios.estruturas.hashmap;

/**
 * Representa uma entrada (chave-valor) em um mapa de hash.
 * Também contém uma referência para a próxima entrada, usada para resolução de colisões (encadeamento).
 */
public class Entry {
    public int key;
    public int value;
    public Entry next; // Usado para encadeamento de colisões

    /**
     * Construtor para criar uma nova entrada.
     * @param key A chave inteira da entrada.
     * @param value O valor inteiro associado à chave.
     */
    public Entry(int key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }

    @Override
    public String toString() {
        return "{" + key + "=" + value + "}";
    }
}