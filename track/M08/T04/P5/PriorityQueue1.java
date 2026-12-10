
import java.util.PriorityQueue;

class PriorityQueue1 {

    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(30);
        pq.add(10);
        pq.add(20);
        System.err.println(pq); // displays lowest element as highest priority in first place 
        pq.add(5);
        System.err.println(pq);
        pq.add(1);
        System.err.println(pq);
        pq.remove(); // removes first place value- lowest element with highest priority
        System.err.println(pq);

    }
}
