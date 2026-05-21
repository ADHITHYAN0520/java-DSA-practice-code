import java.util.Scanner;

public class alpha {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        // Check whether alphabet or not
        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
            System.out.println("It is an Alphabet");
        } 
        else {
            System.out.println("It is Not an Alphabet");
        }

        sc.close();
    }
}