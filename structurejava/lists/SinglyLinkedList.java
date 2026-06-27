package structurejava.lists;

import structurejava.interfaces.List;
import structurejava.nodes.Node;

/**
 * Implementação de uma lista simplesmente encadeada.
 * Cada elemento possui referência apenas para o próximo nó da lista.
 *
 * @param <T> tipo dos elementos armazenados na lista.
 * @author Diogo Silva Rodrigues Nunes
 */
public class SinglyLinkedList<T> implements List<T> {

    private Node<T> head;
    private int size;

    /**
     * Constrói uma lista simplesmente encadeada vazia.
     */
    public SinglyLinkedList() {
        head = null;
        size = 0;
    }

    /**
     * Adiciona um elemento ao final da lista.
     *
     * @param value elemento a ser inserido.
     */
    @Override
    public void add(T value) {

        Node<T> newNode = new Node<>(value);

        if (head == null) {
            head = newNode;
        } else {

            Node<T> current = head;

            while (current.getNext() != null) {
                current = current.getNext();
            }

            current.setNext(newNode);
        }

        size++;
    }

    /**
     * Remove um elemento da lista.
     *
     * @param value elemento a ser removido.
     * @return true se o elemento foi removido, false caso contrário.
     */
    @Override
    public boolean remove(T value) {

        if (head == null) {
            return false;
        }

        if (head.getData().equals(value)) {
            head = head.getNext();
            size--;
            return true;
        }

        Node<T> current = head;

        while (current.getNext() != null) {

            if (current.getNext().getData().equals(value)) {
                current.setNext(current.getNext().getNext());
                size--;
                return true;
            }

            current = current.getNext();
        }

        return false;
    }

    /**
     * Retorna a quantidade de elementos da lista.
     *
     * @return número de elementos armazenados.
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Verifica se a lista está vazia.
     *
     * @return true se a lista estiver vazia, false caso contrário.
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Remove todos os elementos da lista.
     */
    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    /**
     * Verifica se um elemento está presente na lista.
     *
     * @param value elemento a ser procurado.
     * @return true se o elemento for encontrado, false caso contrário.
     */
    @Override
    public boolean contains(T value) {

        Node<T> current = head;

        while (current != null) {

            if (current.getData().equals(value)) {
                return true;
            }

            current = current.getNext();
        }

        return false;
    }

    /**
     * Retorna o elemento armazenado em uma posição da lista.
     *
     * @param index posição desejada.
     * @return elemento encontrado ou null caso o índice seja inválido.
     */
    @Override
    public T get(int index) {

        if (index < 0 || index >= size) {
            return null;
        }

        Node<T> current = head;

        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }

        return current.getData();
    }

    /**
     * Inverte a ordem dos elementos da lista.
     */
    @Override
    public void reverse() {

        Node<T> previous = null;
        Node<T> current = head;
        Node<T> next;

        while (current != null) {

            next = current.getNext();
            current.setNext(previous);

            previous = current;
            current = next;
        }

        head = previous;
    }

    /**
     * Insere um elemento mantendo a lista em ordem crescente.
     * O tipo armazenado deve implementar a interface Comparable.
     *
     * @param value elemento a ser inserido.
     */
    public void addOrdered(T value) {

        if (!(value instanceof Comparable)) {
            add(value);
            return;
        }

        Node<T> newNode = new Node<>(value);

        if (head == null ||
                ((Comparable<T>) value).compareTo(head.getData()) <= 0) {

            newNode.setNext(head);
            head = newNode;
            size++;
            return;
        }

        Node<T> current = head;

        while (current.getNext() != null &&
                ((Comparable<T>) current.getNext().getData()).compareTo(value) < 0) {

            current = current.getNext();
        }

        newNode.setNext(current.getNext());
        current.setNext(newNode);
        size++;
    }

    /**
     * Concatena outra lista ao final da lista atual.
     *
     * @param other lista que será concatenada.
     */
    public void concat(SinglyLinkedList<T> other) {

        if (other == null || other.isEmpty()) {
            return;
        }

        if (this.isEmpty()) {
            this.head = other.head;
            this.size = other.size();
            return;
        }

        Node<T> current = head;

        while (current.getNext() != null) {
            current = current.getNext();
        }

        current.setNext(other.head);
        this.size += other.size();
    }

    /**
     * Exibe todos os elementos da lista.
     */
    public void printList() {

        Node<T> current = head;

        while (current != null) {
            System.out.print(current.getData() + " -> ");
            current = current.getNext();
        }

        System.out.println("null");
    }
}