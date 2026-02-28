package DSA;

import java.util.Scanner;

public class Selection_sort {

    static void helper(int[] arr){
        int n = arr.length;

        for(int i=0;i<n-1;i++){
            int idx = i;
            for(int j=i+1;j<n;j++){
                if(arr[j] < arr[idx]){
                    idx = j;
                }
            }

            int temp = arr[idx];
            arr[idx] = arr[i];
            arr[i] = temp;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            int val = sc.nextInt();
            arr[i] = val;
        }

      helper(arr);

        for(int i : arr){
            System.out.print(i + " ");
        }
    }
}
