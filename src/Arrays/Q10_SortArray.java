package Arrays;

import java.util.Arrays;

public class Q10_SortArray {
    static void sortArray(int[]arr){
        for(int i=0; i<arr.length; i++){
            for(int j =i+1; j<arr.length; j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int []arr = {40, 10, 70, 20, 50, 80, 30, 60};
        sortArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}
