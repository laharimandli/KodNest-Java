
import java.util.ArrayList;
import java.util.Collections;

class Collections1 {

    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(80);
        marks.add(40);
        marks.add(60);
        System.out.println(Collections.min(marks));
        System.out.println(Collections.max(marks));
        Collections.sort(marks);
        System.out.println(marks);
        Collections.reverse(marks);
        System.out.println(marks);
    }
}
