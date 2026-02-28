package Functional_Interface;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class FucInt1 {

    public static void main(String[] args) {

        List<String> l = new ArrayList<>();

        l.add("Ayush");
        l.add("Kumar");
        l.add("king");

        Consumer<String> con = new Consumer<>() {
            @Override

            public void accept(String s) {
                System.out.print(s.length() + " ");
            }


        };




        List<Integer> l1 = new ArrayList<>();

        l1.add(1);

        l1.stream().forEach(x -> System.out.println(x));
    }
}
