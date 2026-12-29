package com.javaforge.datastructures;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * A generic last-in, first-out stack backed by a resizable array.
 *
 * <p>The stack grows automatically when an element is pushed onto a full
 * backing array. Calling {@link #pop()} or {@link #peek()} on an empty stack
 * throws {@link NoSuchElementException}.</p>
 *
 * @param <T> the type of elements stored in the stack
 */
public class ArrayStack<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] elements;
    private int size;

    /**
     * Creates an empty stack with the default initial capacity.
     */
    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Creates an empty stack with the requested initial capacity.
     *
     * @param initialCapacity the initial capacity of the backing array
     * @throws IllegalArgumentException if {@code initialCapacity} is not positive
     */
    public ArrayStack(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException(
                    "Initial capacity must be greater than zero."
            );
        }
        elements = new Object[initialCapacity];
    }

    /**
     * Pushes an element onto the top of this stack.
     *
     * @param item the element to add
     */
    public void push(T item) {
        ensureCapacity();
        elements[size++] = item;
    }

    /**
     * Removes and returns the element at the top of this stack.
     *
     * @return the removed top element
     * @throws NoSuchElementException if the stack is empty
     */
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty.");
        }

        int topIndex = --size;
        T item = (T) elements[topIndex];
        elements[topIndex] = null;
        return item;
    }

    /**
     * Returns, but does not remove, the element at the top of this stack.
     *
     * @return the top element
     * @throws NoSuchElementException if the stack is empty
     */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty.");
        }
        return (T) elements[size - 1];
    }

    /**
     * Returns whether this stack contains no elements.
     *
     * @return {@code true} if the stack is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the number of elements in this stack.
     *
     * @return the current stack size
     */
    public int size() {
        return size;
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            int newCapacity = Math.max(elements.length * 2, 1);
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }
}
