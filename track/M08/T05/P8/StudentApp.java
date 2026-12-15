
import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student obj) {
        return this.roll - obj.roll; // 1- Greater , -1 - Lesser , 0 - equal 
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }

}

class StudentApp {

    public static void main(String args[]) {
        Student s1 = new Student(51, "Amith", 80.5);
        Student s2 = new Student(22, "Rohit", 70.5);
        Student s3 = new Student(31, "Mohit", 60.5);
        ArrayList al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);
        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);

    }
}
