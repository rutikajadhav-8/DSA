package Arrays;

public class Q29_NextPermutation {
    private static void reverse(int[]nums, int i, int j){
        while(i < j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
    public static void nextPermutation(int[] nums) {
        // find pivot
        int pivot = -1, n = nums.length;

        for(int i = n - 2; i >= 0; i--){
            if(nums[i] < nums[i+1]){
                pivot = i;
                break;
            }
        }

        //if not pivot
        if(pivot == -1){
            reverse(nums, 0, n-1);
            return;
        }

        // next larger element
        for(int i = n - 1; i > pivot; i--){
            if(nums[i] > nums[pivot]){
                int temp = nums[i];
                nums[i] = nums[pivot];
                nums[pivot] = temp;
                break;
            }
        }

        // reverse elements after pivot
        reverse(nums, pivot+1, n-1);
    }

    public static void main(String[] args) {
        int[]nums = {1,2,3};
        nextPermutation(nums);

        for(int i = 0; i < nums.length; i++){
            System.out.print(nums[i] + " ");
        }
    }
}
