
import java.util.ArrayDeque;

class ArrayDeque1 {

    public static void main(String args[]) {
        ArrayDeque ad = new ArrayDeque();
        ad.add(10); // add element at last 
        ad.add(20);
        ad.add(30);
        System.out.println(ad);
        ad.addFirst(90); // add element at first
        ad.addFirst(88);
        ad.addFirst(77);
        System.out.println(ad);
        System.out.println(ad.remove()); // removes first element
        System.out.println(ad.removeFirst()); // removes first element
        System.out.println(ad);
        System.out.println(ad.removeLast()); // removes element at last
        System.out.println(ad);
        System.out.println(ad.removeLast());
        System.out.println(ad);
        System.out.println(ad.poll()); // removes element at first
        System.out.println(ad);
        System.out.println(ad.pollFirst()); // removes element at first
        System.out.println(ad);
        //System.out.println(ad.remove()); // NoSuchElementFound exception
        System.out.println(ad.poll()); // null

    }
}
