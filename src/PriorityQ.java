import java.util.*;

public class PriorityQ {

    public static void main(String args[]) {
        PriorityQueue<String> pq = new PriorityQueue<>();
        pq.offer("a");
        pq.offer("b");
        pq.offer("c");
        pq.offer("d");
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.peek());
    }
}