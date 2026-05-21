public class fibo {
    void fiboseries(int n,int a,int  b){
        if(n==0){
            return;
        }
       
        System.out.println(a+" ");
        fiboseries(n-1,b,a+b);

    }
    public static void main(String[] args) {
        fibo obj=new fibo();
        obj.fiboseries(5, 0, 1);
    }
}
