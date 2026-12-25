
import java.util.ArrayList;

class Filter {

    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(45);
        marks.add(80);
        marks.add(35);
        marks.add(90);
        marks.add(60);
        System.out.println(marks);
        marks.stream()
                .filter(mark -> mark > 50)
                .forEach(mark -> System.out.println(mark));

        marks.stream()
                .map(mark -> mark + 5)
                .forEach(mark -> System.out.println(mark));
        System.out.println(marks);
    }
}
