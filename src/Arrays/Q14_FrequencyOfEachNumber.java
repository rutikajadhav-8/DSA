package Arrays;

import java.util.HashMap;
import java.util.Map;

public class Q14_FrequencyOfEachNumber {
    static void frequency(int[]arr){
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i : arr){
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for(Map.Entry<Integer, Integer>entry : map.entrySet()){
            System.out.println(entry.getKey() + " " + "appears"+" " + entry.getValue()+ " " + "times");
        }
    }
    public static void main(String[] args) {
        int[]arr = {10, 20, 10, 30, 20, 10};
        frequency(arr);

    }
}
