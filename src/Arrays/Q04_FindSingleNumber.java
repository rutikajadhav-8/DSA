package Arrays;

import java.util.HashMap;

public class Q04_FindSingleNumber {
    static int singleNum(int[]arr){
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int num : arr) {
            if (freq.get(num) == 1) {
                return num;
            }
        }

        return -1;
    }
    public static void main(String[]args){
        int[]arr ={2,2,1};
        System.out.println(singleNum(arr));

    }
}
