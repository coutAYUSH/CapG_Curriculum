package Collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


class MyCmp implements Comparator<String> {

    @Override
    public int compare(String s1, String s2){

        int n = s1.length();
        int m = s2.length();

        return Integer.compare(n,m);
    }

}

public class Collection1 {





    public static void main(String[] args) {

        List<String> l = new ArrayList<>();

        l.add("Ayush");
        l.add("dcs");
        l.add("surya");
        l.add("n");

        l.sort(new MyCmp());

        for(String i : l){
            System.out.print(i + " ");
        }
    }
}
