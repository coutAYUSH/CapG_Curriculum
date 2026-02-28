package DSA;

import java.util.Scanner;

public class Quick_sort {


    static int partition(int[] arr, int l,int r){
        int pivot = arr[r];
        int i = l-1;
        for(int j =l;j<r;j++){
           if(arr[j] < pivot){
               i++;
               int temp = arr[i];
               arr[i] = arr[j];
               arr[j] = temp;
           }
        }

        int temp = arr[i+1];
        arr[i+1] = arr[r];
        arr[r] = temp;

        return (i+1);
    }

    static  void helper(int[] arr,int l,int r){

        if(l<r){
            int idx = partition(arr,l,r);

            helper(arr,l,idx-1);
            helper(arr,idx+1,r);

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

        helper(arr,0,arr.length-1);

        for(int i : arr){
            System.out.print(i + " ");
        }

    }
}
