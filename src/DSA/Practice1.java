package DSA;

import java.util.*;


class MyCmp2 implements Comparator<String>{


    @Override
    public int compare(String s1, String s2){

        int s = Integer.compare(s1.length(), s2.length());

        return s;

        /*
          s == 0 -> s1 == s2
          s < 0 -> s1 < s2
          s > 0 -> s1 > s2
         */




    }
}


public class Practice1 {


    public static void main(String[] args) {


        List<String> l1 = new ArrayList<>();

        l1.add("abc");
        l1.add("abcd");
        l1.add("ab");
        l1.add("bcda");

        System.out.println(l1);

        l1.sort(new MyCmp2());

        System.out.println(l1);
    }
}



