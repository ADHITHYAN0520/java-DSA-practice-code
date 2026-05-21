import java.util.Scanner;
public class inex{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String binary=sc.next();
    for(int i=binary.length()-1;i>=0;i--){
        int val = binary.charAt(i)-'0';
        System.out.print(val);
    }
}
}