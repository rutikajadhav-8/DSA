package Arrays;

public class Q05_FindLargestNumber {
    static int largestNum(int[]arr){
        int largest = Integer.MIN_VALUE;

      for(int i : arr){
          if(i > largest){
              largest = i;
          }
      }
      return largest;
    }
    public static void main(String[] args) {
        int[]arr = {10,14,40,80, 25, 75};
        System.out.println(largestNum(arr));
    }
}
