package PriorityQueue;

import java.util.PriorityQueue;

public class PriorityQueueClass {
    int priority;
    String name;
    public PriorityQueueClass(int priority, String name)
    {
        this.priority = priority;
        this.name = name;
    }
    public static void main(String[] args)
    {
        PriorityQueue<PriorityQueueClass> pq = new PriorityQueue<>(
                (a, b) -> a.priority - b.priority
        );

        pq.add(new PriorityQueueClass(2, "Low"));
        pq.add(new PriorityQueueClass(1, "High"));

        System.out.println(pq.poll().name);
        System.out.println(pq.poll().name);
    }
}
