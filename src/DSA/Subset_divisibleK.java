package DSA;

public class Subset_divisibleK {

    static int helper(int[] arr, int sum,int idx,int k){
        if(idx >= arr.length){
            if( sum != 0 && sum  % k ==0){
                return 1;
            }else{
                return 0;
            }
        }

        int notpick = helper(arr,sum,idx+1,k);
        int pick = helper(arr,sum+arr[idx],idx+1,k);

        return (notpick+pick);
    }

    public static void main(String[] args) {
        int[] arr = {3,1,7,5};
        int k = 6;

        System.out.println(helper(arr,0,0,k));

    }
}
