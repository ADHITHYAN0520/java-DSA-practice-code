import java.util.Scanner;
public class program12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int div = 1;
        while(div<=n/2){
            if(n%div==0){
                System.out.println(div+" ");
            }
            div++;
        }
        System.out.print(n);
 
    }
     
}
