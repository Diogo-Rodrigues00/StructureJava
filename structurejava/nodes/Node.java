package structurejava.nodes;

/**
 * Representa um nó de uma lista simplesmente encadeada.
 * Cada nó armazena um elemento e possui uma referência
 * para o próximo nó da lista.
 *
 * @param <T> tipo do elemento armazenado no nó.
 * @author Diogo Silva Rodrigues Nunes
 */
public class Node<T> {

    private T data;
    private Node<T> next;

    /**
     * Cria um novo nó contendo o elemento informado.
     *
     * @param data elemento que será armazenado no nó.
     */
    public Node(T data) {
        this.data = data;
        this.next = null;
    }

    /**
     * Retorna o elemento armazenado no nó.
     *
     * @return elemento armazenado.
     */
    public T getData() {
        return data;
    }

    /**
     * Retorna o próximo nó da lista.
     *
     * @return referência para o próximo nó.
     */
    public Node<T> getNext() {
        return next;
    }

    /**
     * Define o próximo nó da lista.
     *
     * @param next referência para o próximo nó.
     */
    public void setNext(Node<T> next) {
        this.next = next;
    }
}