// src/main/java/com/desafios/estruturas/hashmap/MyHashMap.java
package com.desafios.estruturas.hashmap;

/**
 * Implementação de uma estrutura de dados de Mapa de Hash com tamanho fixo (10 buckets)
 * que aceita somente inteiros (chave e valor).
 * Utiliza encadeamento separado para resolução de colisões.
 * Não utiliza a classe HashMap da linguagem Java.
 */
public class MyHashMap {
    private Entry[] buckets; // Array de buckets para armazenar as entradas
    private int capacity;    // Capacidade do array de buckets
    private int size;        // Número total de pares chave/valor no mapa

    /**
     * Construtor para criar um novo mapa de hash com capacidade fixa.
     * O exercício especifica 10 elementos (buckets).
     */
    public MyHashMap() {
        this.capacity = 10; // Tamanho fixo de 10 elementos (buckets) conforme o desafio
        this.buckets = new Entry[capacity];
        this.size = 0;
    }

    /**
     * Função hash simples: usa o operador módulo para distribuir as chaves pelos buckets.
     * @param key A chave a ser hashificada.
     * @return O índice do bucket correspondente.
     */
    private int getBucketIndex(int key) {
        // Usa valor absoluto para garantir que o resultado seja positivo,
        // já que o operador % em Java pode retornar um número negativo para operandos negativos.
        return Math.abs(key % capacity);
    }

    /**
     * Adiciona o par chave/valor ao mapa. Se a chave já existir, o valor é atualizado.
     * @param key A chave inteira.
     * @param value O valor inteiro.
     */
    public void put(int key, int value) {
        int bucketIndex = getBucketIndex(key);
        Entry head = buckets[bucketIndex];

        // Percorre a lista para verificar se a chave já existe
        Entry current = head;
        while (current != null) {
            if (current.key == key) {
                current.value = value; // Atualiza o valor se a chave já existe
                System.out.println("Updated: Key=" + key + ", Value=" + value);
                return;
            }
            current = current.next;
        }

        // Se a chave não existe, adiciona uma nova entrada no início do bucket
        Entry newEntry = new Entry(key, value);
        newEntry.next = head;
        buckets[bucketIndex] = newEntry;
        size++;
        System.out.println("Put: Key=" + key + ", Value=" + value);
    }

    /**
     * Remove o par chave/valor associado à chave fornecida.
     * @param key A chave a ser removida.
     * @return O valor associado à chave removida.
     * @throws IllegalArgumentException se a chave não for encontrada.
     */
    public int delete(int key) {
        int bucketIndex = getBucketIndex(key);
        Entry head = buckets[bucketIndex];

        Entry current = head;
        Entry previous = null;

        while (current != null) {
            if (current.key == key) {
                // Chave encontrada, remove-a da lista
                if (previous == null) { // É o primeiro elemento do bucket
                    buckets[bucketIndex] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                System.out.println("Deleted: Key=" + key + ", Value=" + current.value);
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        throw new IllegalArgumentException("Chave não encontrada: " + key);
    }

    /**
     * Retorna o valor associado à chave passada via parâmetro.
     * @param key A chave a ser buscada.
     * @return O valor associado à chave, ou null se a chave não for encontrada.
     */
    public Integer get(int key) {
        int bucketIndex = getBucketIndex(key);
        Entry head = buckets[bucketIndex];

        Entry current = head;
        while (current != null) {
            if (current.key == key) {
                System.out.println("Get: Key=" + key + ", Value=" + current.value);
                return current.value;
            }
            current = current.next;
        }
        System.out.println("Get: Key=" + key + ", Value=null (not found)");
        return null; // Chave não encontrada
    }

    /**
     * Remove todos os elementos do mapa.
     */
    public void clear() {
        buckets = new Entry[capacity]; // Cria um novo array de buckets vazio
        size = 0;
        System.out.println("Map cleared.");
    }

    /**
     * Retorna o número de pares chave/valor no mapa.
     * @return O tamanho do mapa.
     */
    public int size() {
        return size;
    }

    /**
     * Verifica se o mapa está vazio.
     * @return true se o mapa não contiver pares chave/valor, false caso contrário.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Imprime o conteúdo do mapa, bucket por bucket.
     */
    public void printHashMap() {
        System.out.println("--- Current HashMap Content (Size: " + size + ") ---");
        for (int i = 0; i < capacity; i++) {
            System.out.print("Bucket " + i + ": ");
            Entry current = buckets[i];
            if (current == null) {
                System.out.println("[Empty]");
            } else {
                System.out.print("[");
                while (current != null) {
                    System.out.print(current);
                    if (current.next != null) {
                        System.out.print(" -> ");
                    }
                    current = current.next;
                }
                System.out.println("]");
            }
        }
        System.out.println("-------------------------------------");
    }
}