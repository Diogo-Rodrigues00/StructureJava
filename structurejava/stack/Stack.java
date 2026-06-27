package structurejava.stack;

import structurejava.nodes.Node;

/**
 * Implementação de uma pilha dinâmica utilizando nós encadeados.
 * A pilha segue o princípio LIFO (Last In, First Out),
 * onde o último elemento inserido é o primeiro a ser removido.
 *
 * @param <T> tipo dos elementos armazenados na pilha.
 * @author Diogo Silva Rodrigues Nunes
 */
public class Stack<T> {

    private Node<T> top;
    private int size;

    /**
     * Constrói uma pilha vazia.
     */
    public Stack() {
        top = null;
        size = 0;
    }

    /**
     * Insere um elemento no topo da pilha.
     *
     * @param value elemento a ser inserido.
     */
    public void push(T value) {

        Node<T> newNode = new Node<>(value);

        newNode.setNext(top);
        top = newNode;

        size++;
    }

    /**
     * Remove e retorna o elemento do topo da pilha.
     *
     * @return elemento removido ou null caso a pilha esteja vazia.
     */
    public T pop() {

        if (isEmpty()) {
            return null;
        }

        T value = top.getData();

        top = top.getNext();

        size--;

        return value;
    }

    /**
     * Retorna o elemento do topo da pilha sem removê-lo.
     *
     * @return elemento do topo ou null caso a pilha esteja vazia.
     */
    public T peek() {

        if (isEmpty()) {
            return null;
        }

        return top.getData();
    }

    /**
     * Verifica se um elemento está presente na pilha.
     *
     * @param value elemento a ser procurado.
     * @return true se o elemento for encontrado, false caso contrário.
     */
    public boolean contains(T value) {

        Node<T> current = top;

        while (current != null) {

            if (current.getData().equals(value)) {
                return true;
            }

            current = current.getNext();
        }

        return false;
    }

    /**
     * Verifica se a pilha está vazia.
     *
     * @return true se a pilha estiver vazia, false caso contrário.
     */
    public boolean isEmpty() {
        return top == null;
    }

    /**
     * Retorna a quantidade de elementos armazenados na pilha.
     *
     * @return número de elementos da pilha.
     */
    public int size() {
        return size;
    }

    /**
     * Remove todos os elementos da pilha.
     */
    public void clear() {
        top = null;
        size = 0;
    }

    /**
     * Exibe todos os elementos da pilha, do topo até a base.
     */
    public void printStack() {

        Node<T> current = top;

        System.out.println("Topo");

        while (current != null) {
            System.out.println(current.getData());
            current = current.getNext();
        }

        System.out.println("null");
    }
}