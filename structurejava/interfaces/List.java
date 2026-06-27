package structurejava.interfaces;

public interface List<T> {

    void add(T value);

    boolean remove(T value);

    int size();

    boolean isEmpty();

    void clear();

    boolean contains(T value);

    T get(int index);

    void reverse();
}