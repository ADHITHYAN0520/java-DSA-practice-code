import java.util.Arrays;
import java.util.Scanner;

public class  selection{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int a[] = new int[m];
        for(int i=0;i<m;i++){
            a[i]=sc.nextInt();
        }
        int n= a.length;
        for(int i=0;i<n-1;i++){
            int minindex=i;
            for(int j=i+1;j<n;j++){
                if(a[minindex]>a[j]){
                    minindex=j;
                }
                int temp=a[minindex];
                a[minindex]=a[i];
                a[i]=temp;
            }
            System.out.println(Arrays.toString(a));

        }
    }
}