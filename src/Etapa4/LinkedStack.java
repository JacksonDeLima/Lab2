package Etapa4;

public class LinkedStack<E> implements Stack<E> {
    private Node<E> topNode;
    private int size;

    public LinkedStack() {
        this.topNode = null;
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
    public void push(E element) throws OverflowException {
        Node<E> novo = new Node<>(element);
        novo.setNext(topNode);
        topNode = novo;
        size++;
    }

    @Override
    public E pop() throws UnderflowException {
        if (isEmpty()) {
            throw new UnderflowException();
        }

        E removido = topNode.getElement();
        topNode = topNode.getNext();
        size--;
        return removido;
    }

    @Override
    public E top() throws UnderflowException {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        return topNode.getElement();
    }
}
