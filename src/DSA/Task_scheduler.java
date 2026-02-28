package DSA;

import java.util.*;


class Pair{
    Character ch;
    int f;
    Pair(char ch, int f){
        this.ch = ch;
        this.f = f;
    }
}

public class Task_scheduler {
    public static void main(String[] args) {
        char[] arr = {'A','C','A','B','D','B'};
        int n = 1;
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> b.f - a.f);

        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            pq.add(new Pair(entry.getKey(), entry.getValue()));
        }

        int time =0;

        while(!pq.isEmpty()){
           List<Pair> temp = new ArrayList<>();
           int count =0;
           while (count <= n){
               temp.add(pq.poll());
           }


        }
    }
}
