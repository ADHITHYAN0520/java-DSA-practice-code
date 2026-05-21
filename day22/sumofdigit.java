public class sumofdigit {
    void sumDigit(int n,int sum){
        if(n==0){
            System.out.println(sum);
            return;
        }
        int rem=n%10;
        sum=sum+rem;
        sumDigit(n/10, sum);
    }
    public static void main(String[] args) {
       
        sumofdigit obj=new sumofdigit();
        obj.sumDigit(123, 0);
    }
    
}
