
import java.util.*;

class LinkedList1 {

    public static void main(String[] args) {
        List l1 = new LinkedList();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(40);
        l1.add(50);
        System.out.println(l1);
        l1.addFirst(1000);
        System.out.println(l1);
        l1.addLast(999);
        System.out.println(l1);
        l1.remove(2); // index
        System.out.println(l1);
        System.out.println(l1.get(2)); // index
        System.out.println(l1.size());
        l1.remove(Integer.valueOf(999));
        System.out.println(l1);

    }
}
