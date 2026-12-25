
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

class StudentApp {

    public static void main(String[] args) {
        Student s1 = new Student(11, "Amith", 87.5);
        Student s2 = new Student(12, "Susmith", 68.5);
        Student s3 = new Student(13, "Rohit", 78.5);
        HashMap hm = new HashMap();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);
        System.out.println(hm);
        System.out.println("Keys.........");
        Set res1 = hm.keySet();
        Iterator itr1 = res1.iterator();
        while (itr1.hasNext()) {
            System.out.println(itr1.next());
        }
        System.out.println("Values.........");
        Collection res2 = hm.values();
        Iterator itr2 = res2.iterator();
        while (itr1.hasNext()) {
            System.out.println(itr1.next());
        }

    }
}

class Student {

    int roll;
    String name;
    double marks;

    public Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }

}
