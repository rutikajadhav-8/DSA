package Arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class Q12_RemoveDuplicates {

    static void remove(int []arr){
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for(int i : arr){
            set.add(i);
        }
        System.out.println(set);
    }

    // using two pointers
    static void removeDup(int[]arr){

        Arrays.sort(arr);
        int i=0;

        for(int j=1; j<arr.length; j++){
            if(arr[i] != arr[j]){
                i++;
              arr[i] = arr[j];

            }
        }
        int newLength = i+1;
        System.out.println(Arrays.toString(Arrays.copyOf(arr, newLength)));

    }
    public static void main(String[] args) {
        int[]arr = {10, 20, 30, 20, 40, 10, 50};
//        remove(arr);
         removeDup(arr);
    }
}
