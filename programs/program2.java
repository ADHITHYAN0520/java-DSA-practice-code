import java.util.Scanner;
public class program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks");
        int n = sc.nextInt();
        switch (n/10) {
            case 10:
            case 9:    
                System.out.println("Grade A");
                break;
            case 8:
                System.out.println("Grade B");
                break;
            case 7:    

                System.out.println("Grade C");   
                break; 
            case 6:
                System.out.println("Grade D");    
                break;
            default:
                System.out.println("Failed");
            
        }
    }
}
