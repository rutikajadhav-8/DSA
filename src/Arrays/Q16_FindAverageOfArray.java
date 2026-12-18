package Arrays;

public class Q16_FindAverageOfArray {
    public static void main(String[] args) {
        int[]arr = {10, 70, 30, 45, 50,60};

        int sum = 0;
        for(int i : arr){
            sum += i;
        }

        double average = sum/arr.length;
        System.out.println(average);
    }
}
