package com.supermarket.datastructures;

public class CustomQueue<T> {
    private Node<T> front;
    private Node<T> rear;
    private int size;
    private static final int MAX_SIZE = 4;
    
    private static class Node<T> {
        T data;
        Node<T> next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    public CustomQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }
    
    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        
        if (size >= MAX_SIZE) {
            dequeue();
        }
        
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }
    
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        
        T data = front.data;
        front = front.next;
        
        if (front == null) {
            rear = null;
        }
        
        size--;
        return data;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size >= MAX_SIZE;
    }
    
    public int getSize() {
        return size;
    }
    
    public T[] toArray() {
        if (isEmpty()) {
            return null;
        }
        
        Object[] array = new Object[size];
        Node<T> current = front;
        int index = 0;
        
        while (current != null) {
            array[index++] = current.data;
            current = current.next;
        }
        
        return (T[]) array;
    }
    
    @Override
    public String toString() {
        if (isEmpty()) {
            return "Queue is empty";
        }
        
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = front;
        
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        
        return sb.toString();
    }
}