package Arrays;

import java.util.Arrays;

public class Q02_RepeatAndMissingValues {

    //time complexity = O(n^2), space complexity = O(n^2)
    public static int[] findMissingAndRepeatedValues(int[][]arr){
        int n = arr.length;
        int totalLength = n * n;

        int[]freq = new int[totalLength + 1];

        //count frequency
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                freq[arr[i][j]]++;
            }
        }

        int repeated = -1;
        int missing = -1;

        for(int i=1; i<=totalLength; i++){
            if(freq[i] == 2){
                repeated = i;
            }
            else if(freq[i] == 0){
                missing = i;
            }
        }

        return new int[]{repeated, missing};
    }

    public static void main(String[]args){
        int[][]arr = {{9,1,7}, {8,9,2}, {3,4,6}};
        System.out.println(Arrays.toString(findMissingAndRepeatedValues(arr)));
    }
}