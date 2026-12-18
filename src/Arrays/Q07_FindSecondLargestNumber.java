package Arrays;

public class Q07_FindSecondLargestNumber {
    static int secondLargestNum(int[]arr){
        int largest = Integer.MIN_VALUE;
        int secondLargest=0;

        for(int i : arr){
            if(i > largest){
                secondLargest = largest;
                largest = i;
            } else if(i > secondLargest && i != largest) {
                secondLargest = i;
            }
        }
        return secondLargest;
    }
    public static void main(String[] args) {
        int[]arr = {10,14,40,80, 25};
        System.out.println(secondLargestNum(arr));
    }
}
