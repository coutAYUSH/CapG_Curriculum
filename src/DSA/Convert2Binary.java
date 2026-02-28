package DSA;

import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;
import java.util.Stack;

public class Convert2Binary {

    public static String convert(int n){
        Stack<Integer> st = new Stack<>();
        StringBuilder sb = new StringBuilder();

        while(n > 0){
            int i = n%2;
            st.push(i);
            n = n/2;

        }

        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("Enter the number ");
            int n = sc.nextInt();
            System.out.println();
        }



    }
}
