package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue <T> {
    private final Queue<T> queue;
    private final int maxSize;

    public BlockingQueue(int maxSize) {
        if (maxSize <= 0){
            throw new IllegalArgumentException("maximum size must be positive");
        }
        this.queue = new LinkedList<>();
        this.maxSize = maxSize;
    }

    public synchronized void enqueue (T element) throws InterruptedException {
        while (queue.size() >= maxSize) {
            wait();
        }
        queue.offer(element);
        notifyAll();
    }

    public synchronized T dequeue() throws InterruptedException {
        while (queue.isEmpty()){
            wait();
        }
        T element = queue.poll();
        notifyAll();
        return element;
    }

    public synchronized int size(){
        return queue.size();
    }
}
