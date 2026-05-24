package Etapa3;

import java.util.Objects;

public class StaticList<E> implements List<E> {
    private final Object[] elements;
    private int size;

    public StaticList(int maxSize) {
        this.elements = new Object[maxSize];
        this.size = 0;
    }

    @Override
    public int numElements() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == elements.length;
    }

    @Override
    public void insert(E element, int pos) {
        if (isFull()) {
            throw new OverflowException();
        }
        if (pos < 0 || pos > size) {
            throw new IndexOutOfBoundsException("Posicao invalida: " + pos);
        }

        for (int i = size; i > pos; i--) {
            elements[i] = elements[i - 1];
        }
        elements[pos] = element;
        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E remove(int pos) {
        if (isEmpty()) {
            throw new UnderflowException();
        }
        if (pos < 0 || pos >= size) {
            throw new IndexOutOfBoundsException("Posicao invalida: " + pos);
        }

        E removido = (E) elements[pos];
        for (int i = pos; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = null;
        size--;
        return removido;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E get(int pos) {
        if (pos < 0 || pos >= size) {
            throw new IndexOutOfBoundsException("Posicao invalida: " + pos);
        }
        return (E) elements[pos];
    }

    @Override
    public int search(E element) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(elements[i], element)) {
                return i;
            }
        }
        return -1;
    }

    public int contaElementos(E el) {
        return contaElementosRecursivo(el, 0);
    }

    private int contaElementosRecursivo(E el, int indice) {
        if (indice >= size) {
            return 0;
        }

        int encontrou = Objects.equals(elements[indice], el) ? 1 : 0;
        return encontrou + contaElementosRecursivo(el, indice + 1);
    }
}
