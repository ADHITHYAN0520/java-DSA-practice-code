import java.util.Scanner;
public class program1{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number");
    int n = sc.nextInt();
    if((n&1)==0){
        System.out.println("Even number");
    }else{
        System.out.println("Odd number");
    }
    }
}