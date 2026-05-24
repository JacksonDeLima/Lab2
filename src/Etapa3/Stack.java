package Etapa3;

public interface Stack<E> {
    boolean isEmpty();

    boolean isFull();

    int numElements();

    void push(E element) throws OverflowException;

    E pop() throws UnderflowException;

    E top() throws UnderflowException;
}
