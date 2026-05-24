package Etapa3;

public class StaticStack<E> implements Stack<E> {
    private int top;
    private final Object[] elements;

    public StaticStack(int maxSize) {
        this.elements = new Object[maxSize];
        this.top = -1;
    }

    @Override
    public boolean isEmpty() {
        return top == -1;
    }

    @Override
    public boolean isFull() {
        return top == elements.length - 1;
    }

    @Override
    public int numElements() {
        return top + 1;
    }

    @Override
    public void push(E element) throws OverflowException {
        if (isFull()) {
            throw new OverflowException();
        }
        elements[++top] = element;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E pop() throws UnderflowException {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        E element = (E) elements[top];
        elements[top] = null;
        top--;
        return element;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E top() throws UnderflowException {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        return (E) elements[top];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= top; i++) {
            sb.append(elements[i]);
        }
        return sb.toString();
    }
}
