package com.example;

/**
 * Универсальный стек, реализованный на основе односвязного списка.
 * <p>
 * Поддерживает основные операции: добавление на вершину, просмотр верхнего элемента и удаление.
 * При попытке чтения или удаления из пустого стека исключения не генерируются.
 * </p>
 */
public class Stack<T> {
    
    /**
     * Внутренний класс узла односвязного списка.
     */
    private static class Node<T> {
        T data;
        Node<T> next;
    }
    
    private Node<T> top;

    /**
     * Проверяет, пуст ли стек.
     *
     * @return {@code true}, если стек пуст, иначе {@code false}
     */
    public boolean isEmpty() {
        return top == null;
    }

    /**
     * Добавляет элемент на вершину стека.
     *
     * @param item добавляемый элемент
     */
    public void push(T item) {
        Node<T> node = new Node<>();
        node.data = item;
        node.next = top;
        top = node;
    }

    /**
     * Возвращает верхний элемент без его удаления.
     *
     * @return верхний элемент или {@code null}, если стек пуст
     */
    public T peek() {
        return isEmpty() ? null : top.data;
    }
    
    /**
     * Удаляет верхний элемент из стека.
     * Если стек пуст, метод ничего не делает.
     */
    public void pop() {
        if (!isEmpty()) top = top.next;
    }
}