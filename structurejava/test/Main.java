package structurejava.test;
import structurejava.stack.Stack;
import structurejava.lists.DoublyLinkedList;
import structurejava.lists.SinglyLinkedList;
import structurejava.queue.Queue;
import structurejava.tree.BinarySearchTree;

public class Main {

    public static void main(String[] args) {

        SinglyLinkedList<Integer> list =
                new SinglyLinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println(list.contains(20));
        System.out.println(list.contains(50));
        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println(list.get(5));
        list.printList();
        System.out.println("\nLista invertida:");
        list.reverse();
        list.printList();
        SinglyLinkedList<Integer> ordenada = new SinglyLinkedList<>();

        ordenada.addOrdered(30);
        ordenada.addOrdered(10);
        ordenada.addOrdered(20);
        ordenada.addOrdered(5);
        ordenada.addOrdered(40);

        System.out.println("Lista ordenada:");
        ordenada.printList();
        SinglyLinkedList<Integer> lista1 = new SinglyLinkedList<>();
        lista1.add(10);
        lista1.add(20);

        SinglyLinkedList<Integer> lista2 = new SinglyLinkedList<>();
        lista2.add(30);
        lista2.add(40);

        System.out.println("Lista 1:");
        lista1.printList();

        System.out.println("Lista 2:");
        lista2.printList();

        lista1.concat(lista2);

        System.out.println("Após concatenação:");
        lista1.printList();
        DoublyLinkedList<Integer> listaDupla = new DoublyLinkedList<>();

        listaDupla.add(10);
        listaDupla.add(20);
        listaDupla.add(30);

        System.out.println("Lista Dupla:");
        listaDupla.printList();
        System.out.println(listaDupla.contains(20));
        System.out.println(listaDupla.contains(50));
        System.out.println(listaDupla.get(0));
        System.out.println(listaDupla.get(1));
        System.out.println(listaDupla.get(2));
        System.out.println(listaDupla.get(5));
        listaDupla.remove(20);
        listaDupla.printList();
        System.out.println("Antes de inverter:");
        listaDupla.printList();

        listaDupla.reverse();

        System.out.println("Depois de inverter:");
        listaDupla.printList();
        System.out.println("\n========== STACK ==========");

        Stack<Integer> stack = new Stack<>();

        System.out.println("Pilha vazia? " + stack.isEmpty());

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("\nPilha após inserções:");
        stack.printStack();

        System.out.println("\nTopo: " + stack.peek());

        System.out.println("Contém 20? " + stack.contains(20));
        System.out.println("Contém 100? " + stack.contains(100));

        System.out.println("\nElemento removido: " + stack.pop());

        System.out.println("\nPilha após pop:");
        stack.printStack();

        System.out.println("\nNovo topo: " + stack.peek());

        System.out.println("Quantidade de elementos: " + stack.size());

        stack.clear();

        System.out.println("\nApós clear:");
        System.out.println("Pilha vazia? " + stack.isEmpty());
        System.out.println("\n========== QUEUE ==========");
        BinarySearchTree<Integer> tree = null;
        System.out.println(tree.search(40)); // true
        System.out.println(tree.search(90)); // false

        Queue<Integer> queue = new Queue<>();

        System.out.println("Fila vazia? " + queue.isEmpty());

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        System.out.println("\nFila após inserções:");
        queue.printQueue();

        System.out.println("\nPrimeiro da fila: " + queue.front());

        System.out.println("Contém 30? " + queue.contains(30));
        System.out.println("Contém 100? " + queue.contains(100));

        System.out.println("\nElemento removido: " + queue.dequeue());

        System.out.println("\nFila após dequeue:");
        queue.printQueue();

        System.out.println("\nPrimeiro da fila agora: " + queue.front());

        System.out.println("Quantidade de elementos: " + queue.size());

        queue.clear();

        System.out.println("\nApós clear:");
        System.out.println("Fila vazia? " + queue.isEmpty());
        System.out.println("\n========== ÁRVORE ==========");

        tree = new BinarySearchTree<>();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println("Árvore criada com sucesso!");
        tree = new BinarySearchTree<>();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println(tree.search(40));
        System.out.println(tree.search(90));


    }
}