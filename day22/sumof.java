public class sumof {
    void findSum(int n,int sum){
        if(n==0){
            System.out.println(sum);
            return;
        }
        sum=sum+n;
        findSum(n-1, sum);
    }
    public static void main(String[] args) {
         sumof obj=new sumof();
        obj.findSum(5,0);
    }
                    
    
}
