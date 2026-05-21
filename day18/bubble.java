import java.util.*;
public class bubble {
    public static void main(String[] args) {
        int a[]={5,2,9,1,4};
        int n=a.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }else{
                    System.out.println(Arrays.toString(a));
                }

            }
        }
    }
}
