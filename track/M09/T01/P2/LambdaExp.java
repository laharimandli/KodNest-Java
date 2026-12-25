
@FunctionalInterface
interface ProgramInterface {

    void disp1(int a, int b);
}

class LambdaExp {

    public static void main(String[] args) {
        ProgramInterface p = (a, b) -> {
            System.out.println("Inside disp1");
        };
        p.disp1(10, 20);

    }
}
