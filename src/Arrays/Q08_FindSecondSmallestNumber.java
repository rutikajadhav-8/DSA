package Arrays;

public class Q08_FindSecondSmallestNumber {
    static int secondSmallestNumber(int[]arr){
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = 0;

        for(int i : arr){
            if(i < smallest){
                secondSmallest = smallest;
                smallest = i;
            } else if(i < secondSmallest && i != smallest){
                secondSmallest = i;
            }
        }
        return secondSmallest;
    }
    public static void main(String[] args) {
        int[]arr = {10, 25, 5, 40, 15, 2, 3};
        System.out.println(secondSmallestNumber(arr));

    }
}
