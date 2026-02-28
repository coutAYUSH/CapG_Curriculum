package DSA;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class Stack1 {

    public static List<String> stacklist;

    static boolean helper(String s){
        Stack<Character> st = new Stack<>();

        int n = s.length();
        int i =0;
        while(i<n){
            if(s.charAt(i) == '('){
                st.push(s.charAt(i));

            }else if(s.charAt(i) == ')'){
                if(!st.isEmpty() && st.peek() == '('){
                    st.pop();
                } else if (st.isEmpty()) {
                    return false;
                }
            }

            i++;
        }

        return st.isEmpty();
    }

    public static void main(String[] args) {

        stacklist = new ArrayList<>();

        List<Integer> ans = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of inputs ");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            String s1 = sc.nextLine();
            stacklist.add(s1);
        }

        for(int i=0;i<n;i++){
            if(helper(stacklist.get(i))){
                ans.add(i+1);
            }
        }

        ans.stream().forEach(v -> System.out.print(v+" "));

    }
}
