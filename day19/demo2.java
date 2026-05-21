public class demo2{
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder("hello");
        System.out.println(sb.hashCode());
        System.out.println(sb.append("world"));
        System.out.println(sb.hashCode());
        //insert()
        System.out.println(sb.insert(1, "world"));
        //reverse()
        StringBuilder sb1=new StringBuilder("hello");
        System.out.println(sb1.reverse());
        //deletecharAt()
        System.out.println(sb1.deleteCharAt(1));
    }
}