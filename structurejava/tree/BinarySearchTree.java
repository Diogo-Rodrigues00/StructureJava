package structurejava.tree;

/**
 * Implementação de uma Árvore Binária de Busca (Binary Search Tree - BST).
 * Os elementos armazenados devem implementar a interface Comparable para
 * permitir a comparação durante as operações de inserção e busca.
 *
 * @param <T> tipo dos elementos armazenados na árvore.
 * @author Diogo Silva Rodrigues Nunes
 */
public class BinarySearchTree<T extends Comparable<T>> {

    private TreeNode<T> root;

    /**
     * Constrói uma árvore binária de busca vazia.
     */
    public BinarySearchTree() {
        root = null;
    }

    /**
     * Verifica se a árvore está vazia.
     *
     * @return true se a árvore estiver vazia, false caso contrário.
     */
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Remove todos os elementos da árvore.
     */
    public void clear() {
        root = null;
    }

    /**
     * Retorna a raiz da árvore.
     *
     * @return nó raiz da árvore.
     */
    public TreeNode<T> getRoot() {
        return root;
    }

    /**
     * Insere um novo elemento na árvore.
     *
     * @param value elemento a ser inserido.
     */
    public void insert(T value) {
        root = insert(root, value);
    }

    private TreeNode<T> insert(TreeNode<T> node, T value) {

        if (node == null) {
            return new TreeNode<>(value);
        }

        if (value.compareTo(node.getData()) < 0) {
            node.setLeft(insert(node.getLeft(), value));
        } else if (value.compareTo(node.getData()) > 0) {
            node.setRight(insert(node.getRight(), value));
        }

        return node;
    }

    /**
     * Verifica se um elemento existe na árvore.
     *
     * @param value elemento a ser procurado.
     * @return true se o elemento existir, false caso contrário.
     */
    public boolean search(T value) {
        return search(root, value);
    }

    private boolean search(TreeNode<T> node, T value) {

        if (node == null) {
            return false;
        }

        if (value.compareTo(node.getData()) == 0) {
            return true;
        }

        if (value.compareTo(node.getData()) < 0) {
            return search(node.getLeft(), value);
        }

        return search(node.getRight(), value);
    }

    /**
     * Exibe os elementos da árvore utilizando o percurso em ordem (InOrder).
     * Os elementos são apresentados em ordem crescente.
     */
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(TreeNode<T> node) {

        if (node != null) {

            inOrder(node.getLeft());

            System.out.print(node.getData() + " ");

            inOrder(node.getRight());
        }
    }

    /**
     * Exibe os elementos da árvore utilizando o percurso em pré-ordem (PreOrder).
     */
    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(TreeNode<T> node) {

        if (node != null) {

            System.out.print(node.getData() + " ");

            preOrder(node.getLeft());

            preOrder(node.getRight());
        }
    }

    /**
     * Exibe os elementos da árvore utilizando o percurso em pós-ordem (PostOrder).
     */
    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(TreeNode<T> node) {

        if (node != null) {

            postOrder(node.getLeft());

            postOrder(node.getRight());

            System.out.print(node.getData() + " ");
        }
    }
}