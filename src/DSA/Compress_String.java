package DSA;

import java.util.*;


public class Compress_String {
    public static void main(String[] args) {
         Queue<Character> q = new LinkedList<>();
         Map<Character,Integer> map = new HashMap<>();

         Set<Character> set = new HashSet<>();

         String s = "aabbbbeeeeffggg";

         int n = s.length();

         for(int i=0;i<n;i++){
             char ch = s.charAt(i);
             map.put(ch, map.getOrDefault(ch,0)+1);

             if(!set.contains(ch)){
                 q.add(ch);
                 set.add(ch);
             }
         }

         StringBuilder st = new StringBuilder();

         while(!q.isEmpty()){
             char t = q.poll();
             String temp = t + Integer.toString(map.get(t));
             st.append(temp);
         }

        System.out.println(st.toString());

    }
}
