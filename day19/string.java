public class stringd {
    public static void main(String[] args) {

        String str = new String("hello");

        System.out.println(str.indexOf("world"));
        System.out.println(str.indexOf(101));
        System.out.println(str.lastIndexOf("l"));
        System.out.println(str.substring(1, 4));
        System.out.println(str.substring(2));
    }
}