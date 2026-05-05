package com.example;

import static org.junit.Assert.*;
import org.junit.Test;

public class StackTest {

    @Test
    public void testNewStackIsEmpty() {
        Stack<String> stack = new Stack<>();
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testPushAndPeek() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        assertFalse(stack.isEmpty());
        assertEquals(Integer.valueOf(1), stack.peek());
        stack.push(2);
        stack.push(3);
        assertEquals(Integer.valueOf(3), stack.peek());
    }

    @Test
    public void testPop() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.pop();
        assertEquals(Integer.valueOf(1), stack.peek());
    }

    @Test
    public void testPopOnEmptyStack() {
        Stack<Integer> stack = new Stack<>();
        stack.pop(); // не должно падать
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testPeekOnEmptyStack() {
        Stack<Integer> stack = new Stack<>();
        assertNull(stack.peek());
    }
}