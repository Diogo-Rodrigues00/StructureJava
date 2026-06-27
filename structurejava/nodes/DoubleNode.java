package structurejava.nodes;

/**
 * Representa um nó de uma lista duplamente encadeada.
 * Cada nó armazena um elemento e possui referências
 * para o próximo nó e para o nó anterior.
 *
 * @param <T> tipo do elemento armazenado no nó.
 * @author Diogo Silva Rodrigues Nunes
 */
public class DoubleNode<T> {

    private T data;
    private DoubleNode<T> next;
    private DoubleNode<T> previous;

    /**
     * Cria um novo nó contendo o elemento informado.
     *
     * @param data elemento que será armazenado no nó.
     */
    public DoubleNode(T data) {
        this.data = data;
        this.next = null;
        this.previous = null;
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
     * Define um novo elemento para o nó.
     *
     * @param data novo elemento a ser armazenado.
     */
    public void setData(T data) {
        this.data = data;
    }

    /**
     * Retorna o próximo nó da lista.
     *
     * @return referência para o próximo nó.
     */
    public DoubleNode<T> getNext() {
        return next;
    }

    /**
     * Define o próximo nó da lista.
     *
     * @param next referência para o próximo nó.
     */
    public void setNext(DoubleNode<T> next) {
        this.next = next;
    }

    /**
     * Retorna o nó anterior da lista.
     *
     * @return referência para o nó anterior.
     */
    public DoubleNode<T> getPrevious() {
        return previous;
    }

    /**
     * Define o nó anterior da lista.
     *
     * @param previous referência para o nó anterior.
     */
    public void setPrevious(DoubleNode<T> previous) {
        this.previous = previous;
    }
}