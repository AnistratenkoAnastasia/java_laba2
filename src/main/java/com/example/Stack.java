package com.example;

public class Stack<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
    }
    private Node<T> top;

    public boolean isEmpty() {
        return top == null;
    }

    public void push(T item) {
        Node<T> node = new Node<>();
        node.data = item;
        node.next = top;
        top = node;
    }

    public T peek() {
        return isEmpty() ? null : top.data;
    }
    
    public void pop() {
        if (!isEmpty()) top = top.next;
    }
}
