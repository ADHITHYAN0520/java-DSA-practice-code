import java.util.Scanner;
public class program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal");
        float p = sc.nextFloat();
        System.out.print("Enter rate");
        float r = sc.nextFloat();
        System.out.print("Enter Time");
        float t = sc.nextFloat();
        float si = (p*r*t)/100;
        System.out.println("simple intrest"+si);
    }
    
}
