import java.util.Scanner;
public class program8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b =  sc.nextInt();
        int c = sc.nextInt();
        if(a>b&&a>c){
            System.out.println("A is greater"+a);
        }else if(b>a&&b>c){
            System.out.println("B is greater"+b);
        }else{
            System.out.println("C is greater"+c);   
        }

    }
}