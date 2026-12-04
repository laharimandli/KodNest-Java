
import java.util.HashSet;

class StudentApp {

    public static void main(String[] args) {
        Student s1 = new Student(11, "Anu");
        Student s2 = new Student(12, "Raju");
        Student s3 = new Student(11, "Anu");

        //System.out.println(s1.equals(s2));
        //System.out.println(s1.equals(s3));
        HashSet<Student> hs = new HashSet<>();
        hs.add(s1);
        hs.add(s2);
        hs.add(s3);
        System.out.println(hs);

    }
}

class Student extends Object {

    int roll;
    String name;

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        Student s = (Student) obj;
        return this.roll == s.roll && this.name == s.name;
    }

    @Override
    public int hashCode() {
        return Object.hash(roll, name);
    }

}
