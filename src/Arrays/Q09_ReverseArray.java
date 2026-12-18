package Arrays;

public class Q09_ReverseArray {
    public static void main(String[] args) {
        int[]arr = {10, 25, 5, 40, 15};

        for(int i=arr.length-1; i>=0; i--){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
