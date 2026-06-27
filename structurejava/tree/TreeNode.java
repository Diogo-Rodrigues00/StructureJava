package structurejava.tree;

/**
 * Representa um nó de uma Árvore Binária de Busca.
 * Cada nó armazena um elemento e possui referências
 * para o filho esquerdo e o filho direito.
 *
 * @param <T> tipo do elemento armazenado no nó.
 * @author Diogo Silva Rodrigues Nunes
 */
public class TreeNode<T> {

    private T data;
    private TreeNode<T> left;
    private TreeNode<T> right;

    /**
     * Cria um novo nó com o valor informado.
     *
     * @param data elemento que será armazenado no nó.
     */
    public TreeNode(T data) {
        this.data = data;
        this.left = null;
        this.right = null;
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
     * Altera o elemento armazenado no nó.
     *
     * @param data novo elemento a ser armazenado.
     */
    public void setData(T data) {
        this.data = data;
    }

    /**
     * Retorna o filho esquerdo do nó.
     *
     * @return referência para o filho esquerdo.
     */
    public TreeNode<T> getLeft() {
        return left;
    }

    /**
     * Define o filho esquerdo do nó.
     *
     * @param left novo filho esquerdo.
     */
    public void setLeft(TreeNode<T> left) {
        this.left = left;
    }

    /**
     * Retorna o filho direito do nó.
     *
     * @return referência para o filho direito.
     */
    public TreeNode<T> getRight() {
        return right;
    }

    /**
     * Define o filho direito do nó.
     *
     * @param right novo filho direito.
     */
    public void setRight(TreeNode<T> right) {
        this.right = right;
    }
}