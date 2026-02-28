package DSA;

import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;

public class Maximum_subsequence {
    static void reverse(int[] arr){
        int i=0;
        int j=arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,3,3,2};
        int[] arr2 = {2,1,3,4};
        int k = 3;
        int n = arr.length;
        int sum =0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<k-1;i++){
            pq.add(arr[i]);
            sum += arr[i];

        }


        for(int i= 0;i<n;i++){
            map.put(arr2[i],arr[i]);
        }


        Arrays.sort(arr2);
        reverse(arr2);

        int ans = Integer.MIN_VALUE;
          int min = 0;
        for(int i=k-1;i<n;i++){
           int e = map.get(arr2[i]);
           pq.add(arr[i]);
           int val = ((sum + arr[i]) * arr2[i]) - min;
           ans = Math.max(ans, val);
           min = pq.poll();


        }


        System.out.println(ans);


    }
}
