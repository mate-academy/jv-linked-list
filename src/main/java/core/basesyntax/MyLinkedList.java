
package core.basesyntax;

import java.util.List;

public class MyLinkedList<T> implements MyLinkedListInterface<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    @Override
    public void add(T value) {
        Node<T> newNode = new Node<>(value, null, tail);

        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }

        tail = newNode;
        size++;
    }

    @Override
    public void add(T value, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }

        if (index == size) {
            add(value);
            return;
        }

        Node<T> nextNode = getNode(index);
        Node<T> previousNode = nextNode.prev;
        Node<T> newNode = new Node<>(value, nextNode, previousNode);

        nextNode.prev = newNode;

        if (previousNode == null) {
            head = newNode;
        } else {
            previousNode.next = newNode;
        }

        size++;
    }

    @Override
    public void addAll(List<T> list) {
        for (T value : list) {
            add(value);
        }
    }

    @Override
    public T get(int index) {
        return getNode(index).value;
    }

    @Override
    public T set(T value, int index) {
        Node<T> current = getNode(index);
        T oldValue = current.value;
        current.value = value;
        return oldValue;
    }

    @Override
    public T remove(int index) {
        Node<T> current = getNode(index);
        T removedValue = current.value;
        unlink(current);
        return removedValue;
    }

    @Override
    public boolean remove(T object) {
        Node<T> current = head;

        while (current != null) {
            boolean valuesEqual = object == null
                    ? current.value == null
                    : object.equals(current.value);

            if (valuesEqual) {
                unlink(current);
                return true;
            }

            current = current.next;
        }

        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    private Node<T> getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        if (index < size / 2) {
            Node<T> current = head;

            for (int position = 0; position < index; position++) {
                current = current.next;
            }

            return current;
        } else {
            Node<T> current = tail;

            for (int position = size - 1; position > index; position--) {
                current = current.prev;
            }

            return current;
        }
    }

    private void unlink(Node<T> node) {
        Node<T> previousNode = node.prev;
        Node<T> nextNode = node.next;

        if (previousNode == null) {
            head = nextNode;
        } else {
            previousNode.next = nextNode;
        }

        if (nextNode == null) {
            tail = previousNode;
        } else {
            nextNode.prev = previousNode;
        }

        node.prev = null;
        node.next = null;

        size--;
    }

    private class Node<E> {
        private E value;
        private Node<E> next;
        private Node<E> prev;

        Node(E value, Node<E> next, Node<E> prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }
}
