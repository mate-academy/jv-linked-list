package core.basesyntax;

import java.util.List;
import java.util.Objects;

public class MyLinkedList<T> implements MyLinkedListInterface<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    private static class Node<E> {
        private E value;
        private Node<E> prev;
        private Node<E> next;

        Node(E value) {
            this.value = value;
        }
    }

    @Override
    public void add(T value) {
        Node<T> newNode = new Node<>(value);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
    }

    @Override
    public void add(T value, int index) {
        checkPositionIndex(index);

        if (index == size) {
            add(value);
            return;
        }

        Node<T> nextNode = getNode(index);
        Node<T> previousNode = nextNode.prev;
        Node<T> newNode = new Node<>(value);

        newNode.prev = previousNode;
        newNode.next = nextNode;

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
        checkElementIndex(index);
        return getNode(index).value;
    }

    @Override
    public T set(T value, int index) {
        checkElementIndex(index);

        Node<T> node = getNode(index);
        T previousValue = node.value;
        node.value = value;

        return previousValue;
    }

    @Override
    public T remove(int index) {
        checkElementIndex(index);
        return unlink(getNode(index));
    }

    @Override
    public boolean remove(T object) {
        Node<T> currentNode = head;

        while (currentNode != null) {
            if (Objects.equals(currentNode.value, object)) {
                unlink(currentNode);
                return true;
            }

            currentNode = currentNode.next;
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
        if (index < size / 2) {
            Node<T> currentNode = head;

            for (int currentIndex = 0; currentIndex < index; currentIndex++) {
                currentNode = currentNode.next;
            }

            return currentNode;
        }

        Node<T> currentNode = tail;

        for (int currentIndex = size - 1; currentIndex > index; currentIndex--) {
            currentNode = currentNode.prev;
        }

        return currentNode;
    }

    private T unlink(Node<T> node) {
        final T removedValue = node.value;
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

        node.value = null;
        node.prev = null;
        node.next = null;

        size--;

        return removedValue;
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
}
