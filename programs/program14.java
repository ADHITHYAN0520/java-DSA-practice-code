import java.util.Scanner;
public class program14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        program14 p = new program14();
        int gcd=p.find_gcd(a,b);
        System.out.println("Gcd is: "+gcd);
        int lcm=(a*b)/gcd;
        System.out.println("LCM is "+lcm);
    }
    int find_gcd(int a, int b){
        while(b!=0){
            int rem =a%b;
            a= b;
            b=rem;
        }
        return a;
    }
}
