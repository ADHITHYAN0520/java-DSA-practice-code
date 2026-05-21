import java.util.Scanner; 
public class program23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        int original = num;
        int sum = 0;
        while(num>0){
            int digit = num % 10;
            int fact = 1;
            int i = digit;
            while (i>0) {
                fact = fact * i;
                i--;
    
        }
        sum += fact;
        num = num / 10; 
    }
    if(sum == original){
        System.out.println("Strong Number");
    }else{
        System.out.println("NOT a Strong Number");
    }
    
}
}
