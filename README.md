# Meu Projeto de Estruturas de Dados em Java

Este projeto apresenta implementações personalizadas de estruturas de dados fundamentais (Pilha, Fila, Lista Encadeada e Mapa de Hash) em Java, conforme proposto nos exercícios do material "EspecialistaBackendJava m01_supportmaterial._exercise.pdf". O objetivo é desenvolver soluções eficientes, bem documentadas e que sigam as melhores práticas de programação orientada a objetos.

## Sumário

1.  [Como Executar o Projeto](#como-executar-o-projeto)
2.  [Exercício 1: Implementação de Pilha (MyStack)](#exercício-1-implementação-de-pilha-mystack)
3.  [Exercício 2: Implementação de Fila (MyQueue)](#exercício-2-implementação-de-fila-myqueue)
4.  [Exercício 3: Implementação de Lista Encadeada (MyLinkedList)](#exercício-3-implementação-de-lista-encadeada-mylinkedlist)
5.  [Exercício 4: Análise de Complexidade Assintótica](#exercício-4-análise-de-complexidade-assintótica)
6.  [Desafio: Implementação de Mapa de Hash (MyHashMap)](#desafio-implementação-de-mapa-de-hash-myhashmap)

---

## 1. Como Executar o Projeto

Este projeto foi desenvolvido para ser executado no Spring Tools Suite 4 (STS 4), que é baseado no Eclipse.

### 1.1. Pré-requisitos

*   **Java Development Kit (JDK) 17 ou superior**: Certifique-se de ter um JDK instalado e configurado corretamente.
*   **Spring Tools Suite 4 (STS 4)**: Baixe e instale a versão mais recente.

### 1.2. Importando o Projeto no STS 4

1.  **Crie um novo Projeto Maven/Gradle**:
    *   No STS 4, vá em `File > New > Maven Project` (ou `Gradle Project`).
    *   Selecione "Create a simple project (skip archetype selection)" e clique em `Next`.
    *   Preencha os detalhes do projeto (e.g., Group Id: `com.desafios`, Artifact Id: `MeuProjetoEstruturasDeDados`). Clique em `Finish`.

2.  **Copie os arquivos para o projeto**:
    *   Navegue até a estrutura de pastas do seu novo projeto no sistema de arquivos.
    *   Crie a pasta `src/main/java/com/desafios/estruturas/`.
    *   Dentro dela, crie os subdiretórios `stack`, `queue`, `linkedlist`, `hashmap`.
    *   Copie os arquivos `.java` fornecidos nas seções abaixo para seus respectivos diretórios.
    *   Copie o conteúdo deste `README.md` para a raiz do seu projeto.
    *   Crie o arquivo `MainApplication.java` em `src/main/java/com/desafios/estruturas/` com o código fornecido.

3.  **Atualize o Projeto no STS 4**:
    *   No STS 4, clique com o botão direito no nome do seu projeto no "Package Explorer".
    *   Vá em `Maven > Update Project...` (ou `Gradle > Refresh Gradle Project`).
    *   Certifique-se de que não há erros de compilação.

### 1.3. Executando os Exemplos

A classe `MainApplication.java` contém exemplos de uso para todas as estruturas de dados implementadas.

1.  **Abra `MainApplication.java`**: No "Package Explorer", navegue até `src/main/java/com/desafios/estruturas/MainApplication.java`.
2.  **Execute a Aplicação**: Clique com o botão direito em `MainApplication.java` e selecione `Run As > Java Application`.

O console do STS 4 exibirá a saída de cada exemplo, demonstrando o funcionamento das pilhas, filas, listas encadeadas e mapas de hash.

---

## 2. Exercício 1: Implementação de Pilha (MyStack)

**Descrição da Solução:**
A implementação da pilha (`MyStack`) utiliza um array de inteiros (`int[] elements`) para armazenar os elementos e uma variável `top` para controlar o índice do topo da pilha. A pilha tem uma capacidade fixa definida na sua construção. Os métodos `push`, `pop`, `top`, `isEmpty` e `size` são implementados conforme as especificações, com tratamento de erros básicos para operações em pilhas vazias ou cheias.

**Justificativa para as Decisões de Projeto:**
*   **Array Interno:** Optou-se por um array primitivo (`int[]`) para aderir ao requisito de "aceitar somente inteiros" e demonstrar uma implementação de baixo nível, sem depender de coleções mais avançadas do Java.
*   **`top` como Índice:** A variável `top` aponta para o último elemento inserido. Isso torna as operações `push`, `pop` e `top` eficientes, geralmente de tempo constante.
*   **Capacidade Fixa:** Para a implementação inicial, uma capacidade fixa simplifica o gerenciamento de memória. No entanto, em um cenário de produção, seria crucial implementar um redimensionamento dinâmico do array (e.g., dobrar a capacidade quando o array estiver cheio).
*   **Tratamento de Erros:** Exceções (`IllegalStateException`) são lançadas para indicar tentativas de operar em uma pilha vazia (`pop`, `top`) ou cheia (`push`), comunicando claramente o estado inválido da estrutura.

**Suposições Feitas:**
*   A pilha é de capacidade fixa, conforme mencionado acima.
*   Os métodos `pop` e `top` retornam `null` ou lançam exceção se a pilha estiver vazia. Optei por lançar exceção para um comportamento mais robusto e evitar `NullPointerExceptions` em tipos primitivos.

**Complexidade Assintótica:**
*   **`push()`**: **O(1)** – Adicionar um elemento ao topo é uma operação de tempo constante, assumindo que há espaço disponível e não há redimensionamento do array. Se houvesse redimensionamento, seria O(N) no pior caso.
*   **`pop()`**: **O(1)** – Remover o elemento do topo e ajustar o índice é uma operação de tempo constante.
*   **`top()`**: **O(1)** – Acessar o elemento no topo pelo índice é uma operação de tempo constante.
*   **`isEmpty()`**: **O(1)** – Comparar o índice `top` é tempo constante.
*   **`size()`**: **O(1)** – Retornar a contagem de elementos é tempo constante.

```java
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
}#   T r a b a l h o - f i n a l - J a v a -  
 