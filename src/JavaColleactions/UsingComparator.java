package JavaColleactions;

import java.util.*;

public class UsingComparator {
    public static void main(String[] args) {

        Comparator<String> com = new Comparator<String>(){

            public int compare(String s1, String s2){

                if(s2.length()>= s1.length()){
                    return 1;
                }else{
                    return -1;
                }
            }
        };

        List<String> l = new ArrayList<>();
        l.add("Ayush");
        l.add("Kumar");
        l.add("i");
        l.add("love");
        l.add("you");

        Collections.sort(l,com);
        System.out.println(l);
    }
}
