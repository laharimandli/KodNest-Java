
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

class ListIterator1 {

    public static void main(String args[]) {
        List<String> names = new ArrayList<>();
        names.add("Anu");
        names.add("Ravi");
        names.add("Meena");
        ListIterator<String> it = names.listIterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("Backward: ");
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
        it.next();
        it.set("Lahari");
        System.out.println(names);

    }
}
