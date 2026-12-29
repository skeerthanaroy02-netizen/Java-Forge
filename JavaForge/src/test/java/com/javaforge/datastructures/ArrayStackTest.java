package com.javaforge.datastructures;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ArrayStackTest {

    @Test
    void shouldStartEmpty() {
        ArrayStack<String> stack = new ArrayStack<>();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void shouldFollowLastInFirstOutOrder() {
        ArrayStack<String> stack = new ArrayStack<>();

        stack.push("Java");
        stack.push("Python");
        stack.push("C++");

        assertEquals("C++", stack.pop());
        assertEquals("Python", stack.pop());
        assertEquals("Java", stack.pop());

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void shouldPeekWithoutRemoving() {
        ArrayStack<String> stack = new ArrayStack<>();

        stack.push("Java");
        stack.push("Python");

        assertEquals("Python", stack.peek());
        assertEquals(2, stack.size());
        assertFalse(stack.isEmpty());
        assertEquals("Python", stack.pop());
    }

    @Test
    void shouldGrowAndPreserveElementOrder() {
        ArrayStack<Integer> stack = new ArrayStack<>(2);

        for (int value = 1; value <= 8; value++) {
            stack.push(value);
        }

        assertEquals(8, stack.size());
        for (int value = 8; value >= 1; value--) {
            assertEquals(value, stack.pop());
        }

        assertTrue(stack.isEmpty());
    }

    @Test
    void shouldRejectPopAndPeekWhenEmpty() {
        ArrayStack<String> stack = new ArrayStack<>();

        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void shouldRejectInvalidInitialCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayStack<String>(0));
        assertThrows(IllegalArgumentException.class, () -> new ArrayStack<String>(-1));
    }
}
