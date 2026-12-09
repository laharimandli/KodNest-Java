
class OverridenMethods2 {

    public static void main(String[] args) {
        Monkey m = new Monkey();
        m.eat();
        m.sleep();

        Tiger t = new Tiger();
        t.eat();
        t.sleep();

    }
}

class Animal {

    void eat() {
        System.out.println("Animal eating");
    }

    void sleep() {
        System.out.println("Animal sleeping");
    }

}

class Monkey extends Animal {

    @Override
    void eat() {
        System.out.println("Monkey steals and eats");
    }

}

class Tiger extends Animal {

    @Override
    void eat() {
        System.out.println("Tiger hunts and eats");
    }

}
