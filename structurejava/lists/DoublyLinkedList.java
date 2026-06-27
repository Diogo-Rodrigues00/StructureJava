package structurejava.lists;

import structurejava.nodes.DoubleNode;

public class DoublyLinkedList<T> {

    private DoubleNode<T> head;
    private DoubleNode<T> tail;
    private int size;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
    public void add(T value) {

        DoubleNode<T> newNode = new DoubleNode<>(value);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrevious(tail);
            tail = newNode;
        }

        size++;
    }
    public void printList() {

        DoubleNode<T> current = head;

        while (current != null) {
            System.out.print(current.getData() + " <-> ");
            current = current.getNext();
        }

        System.out.println("null");
    }
    public boolean contains(T value) {

        DoubleNode<T> current = head;

        while (current != null) {

            if (current.getData().equals(value)) {
                return true;
            }

            current = current.getNext();
        }

        return false;
    }
    public T get(int index) {

        if (index < 0 || index >= size) {
            return null;
        }

        DoubleNode<T> current = head;

        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }

        return current.getData();
    }
    public boolean remove(T value) {

        if (head == null) {
            return false;
        }

        // Remove o primeiro nó
        if (head.getData().equals(value)) {

            head = head.getNext();

            if (head != null) {
                head.setPrevious(null);
            } else {
                tail = null;
            }

            size--;
            return true;
        }

        DoubleNode<T> current = head;

        while (current != null) {

            if (current.getData().equals(value)) {

                if (current.getPrevious() != null) {
                    current.getPrevious().setNext(current.getNext());
                }

                if (current.getNext() != null) {
                    current.getNext().setPrevious(current.getPrevious());
                } else {
                    tail = current.getPrevious();
                }

                size--;
                return true;
            }

            current = current.getNext();
        }

        return false;
    }
    public void reverse() {

        DoubleNode<T> current = head;
        DoubleNode<T> temp = null;

        while (current != null) {

            // Troca o próximo pelo anterior
            temp = current.getPrevious();
            current.setPrevious(current.getNext());
            current.setNext(temp);

            current = current.getPrevious();
        }


        temp = head;
        head = tail;
        tail = temp;
    }
}