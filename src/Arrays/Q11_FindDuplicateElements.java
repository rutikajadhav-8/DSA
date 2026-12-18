package Arrays;

import java.util.HashMap;
import java.util.Map;

public class Q11_FindDuplicateElements {

    static void duplicates(int[]arr){
        HashMap<Integer, Integer> map = new HashMap<>();

        //count frequency
        for(int i : arr){
            map.put(i, map.getOrDefault(i, 0) +1);
        }

        //print
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() > 1){
                System.out.println(entry.getKey() + " " + "appears " + entry.getValue() + " times");
            }
        }
    }
    public static void main(String[] args) {
        int[]arr = {10, 20, 40, 20, 40, 10, 40};
        duplicates(arr);
    }
}
