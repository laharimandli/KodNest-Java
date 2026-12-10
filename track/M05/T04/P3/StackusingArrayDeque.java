
import java.util.ArrayDeque;

class StackusingArrayDeque {

    public static void main(String args[]) {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.push(10); // adds element at last
        ad.push(20);
        ad.push(30);
        ad.push(40);
        ad.push(50);
        System.out.println(ad);
        System.out.println(ad.pop()); // remove element at first
        System.out.println(ad);
        System.out.println(ad.pop());
        System.out.println(ad.pop());
        System.out.println(ad.pop());
        System.out.println(ad.pop());
        //System.out.println(ad.remove()); // NoSuchElementException
        System.out.println(ad.poll()); // null
        System.out.println(ad.poll()); // null

    }
}
