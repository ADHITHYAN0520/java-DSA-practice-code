import java.util.*;

public class demo1{
    public static void main(String[] args) {
        String str= new String("hello");
        //uppercase()
      System.out.println(str.toUpperCase());
      //lower()
      String str1=new String("HELLO");
      System.out.println(str1.toLowerCase());
      //trim()
      String str2=new String(" hello world ");
      System.out.println(str2.trim());
      //tochararray()
      String s1="hello world";
      char[] ch=s1.toCharArray();
      System.out.println(Arrays.toString(ch));
      String s2=new String(ch);
      System.out.println(s2);

    }
}