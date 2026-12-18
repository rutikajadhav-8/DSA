package Arrays;

public class Q25_SortArrayOf0s1s2s {
    public static void sortColors(int[] nums) {
        for(int i = 0; i< nums.length; i++){
            for(int j = i+1; j< nums.length; j++){
                if(nums[i] > nums[j]){
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }

            }
        }
    }

    public static void sortColors2(int[] nums) {
        int count0 = 0, count1 = 0, count2 = 0;

        for(int i = 0; i< nums.length; i++){
            if(nums[i] == 0){
                count0++;
            } else if(nums[i] == 1){
                count1++;
            } else {
                count2++;
            }
        }

        int index = 0;
        for(int i =0 ; i < count0; i++){
            nums[index++] = 0;
        }

        for(int i = 0; i< count1; i++){
            nums[index++] = 1;
        }

        for(int i = 0; i< count2; i++){
            nums[index++] = 2;
        }
    }
    public static void main(String[] args) {
        int[] nums = {2,0,2,1,1,0};
//        sortColors(nums);
         sortColors2(nums);

        //print
        for(int i=0; i< nums.length; i++){
            System.out.print(nums[i] + " ");
        }
    }
}
