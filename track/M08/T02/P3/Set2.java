
import java.util.*;

public class Set2 {

    public static void main(String[] args) {
        LinkedHashSet lhs = new LinkedHashSet();
        lhs.add(10);
        lhs.add(20);
        lhs.add(55);
        lhs.add(5);
        lhs.add(999);
        lhs.add(10);
        lhs.add(20);
        System.out.println(lhs);
        LinkedHashSet lhs1 = new LinkedHashSet();
        lhs1.add("Anu");
        lhs1.add("Raju");
        lhs1.add("Zooni");
        lhs1.add("Yuva");
        System.out.println(lhs1);
    }
}
