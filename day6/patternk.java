 
 public class patternk{
    public static void main(String[] args) {
        int row=7;
                int col =5;
        for(int i =1;i<=row;i++){
            for(int j=1;j<=col;j++){

                if(j==1||i+j==6||i-j==2){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}