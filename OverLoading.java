// parameters different hunxa jastai (type, number) class name same hunxa
class Operation {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

}

public class OverLoading {
    public static void main(String[] args) {
        Operation op = new Operation();
        System.out.println(op.add(10, 20));
        System.out.println(op.add(10.5, 20.20));
        System.out.println(op.add(10, 20, 30));

    }
}
