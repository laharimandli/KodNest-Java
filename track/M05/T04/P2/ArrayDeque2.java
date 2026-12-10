
import java.util.ArrayDeque;

class ArrayDeque2 {

    public static void main(String[] args) {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.add(10);
        ad.add(20);
        ad.add(30);
        ad.add(40);
        ad.add(50);
        System.out.println(ad);
        System.out.println(ad.poll()); // remove element at first
        System.out.println(ad);
        System.out.println(ad.peek()); // display element at first
        System.out.println(ad);
        System.out.println(ad.peekFirst()); // display element at first
        System.out.println(ad);
        ad.add(30);
        System.out.println(ad);
        ad.offer(999); // adds element at last
        System.out.println(ad);
        ad.add(888);
        System.out.println(ad);

    }
}
