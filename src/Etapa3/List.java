package Etapa3;

public interface List<E> {
    int numElements();

    boolean isEmpty();

    boolean isFull();

    void insert(E element, int pos);

    E remove(int pos);

    E get(int pos);

    int search(E element);
}
