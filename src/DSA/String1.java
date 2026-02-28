package DSA;

public class String1 {
    public static void main(String[] args) {
        String s = "abcdef";
        String s1 = s.substring(0,2);
        String ns = s.replace(s1,"");
        ns = ns+s1;

        System.out.println(ns);
    }
}
