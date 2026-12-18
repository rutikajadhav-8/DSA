package Arrays;

public class Q19_MoveAllZeroToTheEnd {
    public static void main(String[] args) {
        int[] arr = {0, 10, 0, 20, 30, 0, 40};

        int j = 0;

        for(int i=0; i<arr.length; i++){
            if(arr[i] != 0){
                arr[j] = arr[i];
                j++;
            }
        }

        while (j<arr.length){
            arr[j] = 0;
            j++;
        }

        for(int i : arr){
            System.out.print(i + " ");
        }
    }
}
