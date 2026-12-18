package Arrays;

public class Q17_CommonElementsInTwoArrays {
    public static void main(String[] args) {
        int[]arr = {10, 20, 30, 40, 50, 90};
        int[]arr2 = {30, 40, 60, 70, 80, 20, 100};

        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr2.length; j++){
                if(arr[i] == arr2[j]){
                    System.out.print(arr[i] + " ");
                }
            }
        }
    }
}
