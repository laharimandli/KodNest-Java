
import java.util.ArrayList;
import java.util.Collections;

class Frequency {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(10);
        al.add(10);
        al.add(55);
        al.add(60);
        al.add(10);
        int count = Collections.frequency(al, 10);
        System.out.println("Frequency is: " + count);
    }
}
