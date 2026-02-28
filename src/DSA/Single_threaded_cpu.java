package DSA;

import java.util.*;



public class Single_threaded_cpu {
    public static void main(String[] args) {
        int[][] arr = {{3,2},{4,1},{1,2},{2,4}};
        int n = arr.length;
        int[][] temp = new int[n][3];
        int count =0;
        for(int[] i : arr){
            temp[count][0] = i[0];//enqueue time
            temp[count][1] = i[1];// processing time
            temp[count][2] = count; // index
            count ++;
        }

        Arrays.sort(temp,(a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> a[1] != b[1] ? a[1] - b[1] : a[2]-b[2]);

        List<Integer> ans = new ArrayList<>();

        int time = 0;
        int idx =0;

        while(idx<n || !pq.isEmpty()){
            while(idx < n && temp[idx][0] <= time){
                pq.add(temp[idx]);
                idx++;
            }
            if(!pq.isEmpty()){
                int[] task = pq.poll();
                time += task[1];
                ans.add(task[2]);
            }else{
                time = temp[idx][0];
            }
        }


        System.out.println(ans);


    }
}
