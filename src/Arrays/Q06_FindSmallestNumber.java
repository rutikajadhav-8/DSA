package Arrays;

public class Q06_FindSmallestNumber {
    static int smallestNum(int[]arr){
        int smallest = Integer.MAX_VALUE;

        for(int i : arr){
            if(i < smallest){
                smallest = i;
            }
        }
        return smallest;
    }
    public static void main(String[] args) {
        int[]arr = {10,14,40,80,6,2,25, 75};
        System.out.println(smallestNum(arr));
    }
}
