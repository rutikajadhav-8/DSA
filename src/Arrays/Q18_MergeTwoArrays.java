package Arrays;

public class Q18_MergeTwoArrays {
    public static void main(String[] args) {
        int[] arr1 = {10, 20, 30};
        int[] arr2 = {40, 50, 60};

        int [] arr3 = new int[arr1.length + arr2.length];

        //copy arr1 into arr3
        for(int i=0; i<arr1.length; i++){
            arr3[i] = arr1[i];
        }

        //copy arr2 into arr3
        for(int i=0; i< arr2.length; i++){
            arr3[arr1.length + i] = arr2[i];
        }

        //print
        for(int i=0; i<arr3.length; i++){
            System.out.print(arr3[i] + " ");
        }

    }
}
