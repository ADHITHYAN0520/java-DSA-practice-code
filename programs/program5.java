import java.util.Scanner;
public class program5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the temperature in faherneit");
        float f = sc.nextFloat();
        float c = (f - 32)*5/9;
        System.out.println("Temperature in celsius"+c);
    }
    
}
