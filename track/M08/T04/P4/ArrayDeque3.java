
import java.util.ArrayDeque;

class ArrayDeque3 {

    public static void main(String[] args) {
        ArrayDeque<String> ad = new ArrayDeque<>();
        ad.add("Anu");
        ad.add("Balu");
        ad.add("Shalu");
        ad.add("Raja");
        System.out.println(ad);
        while (!ad.isEmpty()) {
            System.out.println(ad.poll());
        }
        System.out.println(ad);
    }
}
