package DSA;

import java.util.Scanner;

public class Insertion_sort {

    static void helper(int[] arr){

        int n = arr.length;

        for(int i=1;i<n;i++){
            int key = arr[i];
            int j = i-1;

            while(j>=0 && arr[j] > key){
                arr[j+1] = arr[j];
                j -= 1;
            }

            arr[j+1] = key;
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

        for(int i:arr){
            System.out.print(i+" ");
        }


    }
}
