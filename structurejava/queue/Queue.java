package structurejava.queue;

import structurejava.nodes.Node;

/**
 * Implementação de uma fila dinâmica utilizando nós encadeados.
 * A fila segue o princípio FIFO (First In, First Out),
 * onde o primeiro elemento inserido é o primeiro a ser removido.
 *
 * @param <T> tipo dos elementos armazenados na fila.
 * @author Diogo Silva Rodrigues Nunes
 */
public class Queue<T> {

    private Node<T> front;
    private Node<T> rear;
    private int size;

    /**
     * Constrói uma fila vazia.
     */
    public Queue() {
        front = null;
        rear = null;
        size = 0;
    }

    /**
     * Insere um elemento no final da fila.
     *
     * @param value elemento a ser inserido.
     */
    public void enqueue(T value) {

        Node<T> newNode = new Node<>(value);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }

        size++;
    }

    /**
     * Remove e retorna o primeiro elemento da fila.
     *
     * @return elemento removido ou null caso a fila esteja vazia.
     */
    public T dequeue() {

        if (isEmpty()) {
            return null;
        }

        T value = front.getData();

        front = front.getNext();

        if (front == null) {
            rear = null;
        }

        size--;

        return value;
    }

    /**
     * Retorna o primeiro elemento da fila sem removê-lo.
     *
     * @return primeiro elemento da fila ou null caso esteja vazia.
     */
    public T front() {

        if (isEmpty()) {
            return null;
        }

        return front.getData();
    }

    /**
     * Verifica se um elemento está presente na fila.
     *
     * @param value elemento a ser procurado.
     * @return true se o elemento for encontrado, false caso contrário.
     */
    public boolean contains(T value) {

        Node<T> current = front;

        while (current != null) {

            if (current.getData().equals(value)) {
                return true;
            }

            current = current.getNext();
        }

        return false;
    }

    /**
     * Verifica se a fila está vazia.
     *
     * @return true se a fila estiver vazia, false caso contrário.
     */
    public boolean isEmpty() {
        return front == null;
    }

    /**
     * Retorna a quantidade de elementos armazenados na fila.
     *
     * @return número de elementos da fila.
     */
    public int size() {
        return size;
    }

    /**
     * Remove todos os elementos da fila.
     */
    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    /**
     * Exibe todos os elementos da fila do início até o fim.
     */
    public void printQueue() {

        Node<T> current = front;

        System.out.print("Início -> ");

        while (current != null) {
            System.out.print(current.getData() + " -> ");
            current = current.getNext();
        }

        System.out.println("Fim");
    }
}