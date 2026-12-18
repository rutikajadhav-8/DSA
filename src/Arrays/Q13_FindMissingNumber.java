package Arrays;

import java.beans.Introspector;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Q13_FindMissingNumber {

    // using set
    //Time complexity : O(n) & space : O(n)
    static void missingNum(int[]arr){
        HashSet<Integer> set = new HashSet<>();

        for(int i:arr){
            set.add(i);
        }

        for(int i=1; i<=arr.length; i++){
            if(!set.contains(i)){
                System.out.println("Missing Number : " + i);
            }
        }
    }

    //using hashmap
    // Time complexity : O(n) & space : O(n)
    static void missing(int[]arr){
        HashMap<Integer, Boolean> map = new HashMap<>();
        for(int i : arr){
            map.put(i, true);
        }

        for(int i=0; i<= arr.length; i++){
            if(!map.containsKey(i)){
                System.out.println("Missing Number : " + i);
            }
        }
    }
    public static void main(String[] args) {
        int[]arr = {1, 2, 5, 6};
//        missingNum(arr);
        missing(arr);
    }
}
