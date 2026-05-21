public class  demo{
    void subsequence(String s,int idx,String combination){
        if(idx==s.length()){
            System.out.println(combination);
            return;
        }
        subsequence(s, idx+1, combination+s.charAt(idx));

        subsequence(s,  idx+1, combination);
}

        public static void main(String[] args){
            demo d = new demo();
            String s = "abc";
            d.subsequence(s,  0,   " " );
        }
    }
 