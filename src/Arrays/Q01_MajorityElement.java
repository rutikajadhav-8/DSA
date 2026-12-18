package Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Q01_MajorityElement {

    // brute force approach
    // Time Complexity = O(n * n)
    static int majorityElement(int[]arr){
        int n = arr.length;

        for(int i = 0; i<n ; i++){
            int count = 0;

            for(int j = 0; j<n; j++){
                if(arr[j] == arr[i]){
                    count++;
                }
            }

            if( count > n/2){
                return arr[i];
            }
        }

        return -1;
    }

    //optimal solution
    //Time Complexity = O(nlogn)
    static  int majorityElement2(int[]arr){
        Arrays.sort(arr);

        int n= arr.length;
        int count = 1, ans = arr[0];
        for(int i =1; i<n; i++){
            if(arr[i] == arr[i-1]){
                count++;
            } else {
                count = 1;
                ans = arr[i];
            }

            if(count > n/2){
                return ans;
            }
        }
        return ans;
    }

    //moore's voting algorithm
    //Time Complexity = O(n)
    static int majorityElement3(int[]arr){
        int n= arr.length;

        int count =0, ans=0;

        for(int i=0; i<n; i++){

            if(count == 0){
                ans = arr[i];
            }

            if(ans == arr[i]){
                count++;
            } else {
                count--;
            }
        }

        return ans;
    }

    public static void main(String[]args){
        int [] arr = {3,3,4};
//        System.out.println(majorityElement(arr));
//        System.out.println(majorityElement2(arr));
        System.out.println(majorityElement3(arr));
    }
}
