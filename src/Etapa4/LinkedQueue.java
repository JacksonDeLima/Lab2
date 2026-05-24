package Etapa4;

public class LinkedQueue<E> implements Queue<E> {
    private Node<E> firstNode;
    private Node<E> lastNode;
    private int size;

    public LinkedQueue() {
        this.firstNode = null;
        this.lastNode = null;
        this.size = 0;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return false;
    }

    @Override
    public int numElements() {
        return size;
    }

    @Override
    public void enqueue(E element) throws OverflowException {
        Node<E> novo = new Node<>(element);

        if (isEmpty()) {
            firstNode = novo;
            lastNode = novo;
        } else {
            lastNode.setNext(novo);
            lastNode = novo;
        }
        size++;
    }

    @Override
    public E dequeue() throws UnderflowException {
        if (isEmpty()) {
            throw new UnderflowException();
        }

        E removido = firstNode.getElement();
        firstNode = firstNode.getNext();
        size--;

        if (firstNode == null) {
            lastNode = null;
        }

        return removido;
    }

    public E first() throws UnderflowException {
        return front();
    }

    @Override
    public E front() throws UnderflowException {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        return firstNode.getElement();
    }

    @Override
    public E back() throws UnderflowException {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        return lastNode.getElement();
    }
}
