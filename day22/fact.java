public class fact {

    void printNumber(int n) {
        if (n == 1) {
            System.out.println(n);
            return;
        }

        System.out.println(n);
        printNumber(n-1);
        
    
    }

    public static void main(String[] args) {
        fact obj = new fact();
        obj.printNumber(5);
    }
}