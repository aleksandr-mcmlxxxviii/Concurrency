package org.example;

public class Main {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new BlockingQueue<>(5);

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    System.out.println("попытка положить элемент: " + i);
                    queue.enqueue(i);
                    System.out.println("положили элемент: " + i + ", размер очереди: " + queue.size());
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println();
            System.out.println("все элементы переданы");
            System.out.println();
        });

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    System.out.println("попытка забрать элемент");
                    Integer value = queue.dequeue();
                    System.out.println("забрали элемент: " + value + ", размер очереди: " + queue.size());
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
