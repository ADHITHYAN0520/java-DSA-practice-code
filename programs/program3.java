import java.util.Scanner;
public class program3 {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
         int a = sc.nextInt();
         int b = sc.nextInt();
         char operation = sc.next().charAt(0);
         switch (operation) {
            case '+':
                System.out.println("Addition"+(a+b));
                
                break;
            case '-':
                System.out.println("Sub"+(a-b));
                break;
            case '*':
                System.out.println("Multiplication"+(a*b));
                break;
            case '/':
                System.out.println("Divison"+(a/b));
                break;
            default:

                System.out.println("Invalid");
         }
    }
}
