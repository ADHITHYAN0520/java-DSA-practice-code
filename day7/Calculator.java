public class Calculator {

    // without arguments and without return type
    void add() {
        int a = 10, b = 20;
        System.out.println(a + b);
    }

    // with arguments and without return type
    void mul(double a, double b) {
        System.out.println(a * b);
    }

    public static void main(String[] args) {

        Calculator c = new Calculator(); // fixed spelling

        c.add();

        int result = c.sub();
        System.out.println(result);

        c.mul(2.0, 4.0); // correct call

        result = div(4, 2); // static method call
        System.out.println(result);
    }

    // without arguments but with return type
    int sub() {
        int a = 10, b = 5;
        return a - b;
    }

    // with arguments and return type (static)
    static int div(int a, int b) {
        return a / b;
    }
}