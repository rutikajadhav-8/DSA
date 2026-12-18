package Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Q27_FourSum {
    public static List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++){
            if (i > 0 && nums[i] == nums[i-1]) continue;

            for(int j = i + 1; j< nums.length; j++){
                if(j > i+1 && nums[j] == nums[j-1]) continue;

                int p = j + 1, q = nums.length - 1;

                while(p < q){
                    long sum =(long) nums[i] + nums[j] + nums[p] + nums[q];

                    if(sum < target){
                        p++;
                    } else if(sum > target){
                        q--;
                    } else {
                        result.add(Arrays.asList(nums[i], nums[j], nums[p], nums[q]));
                        p++;
                        q--;

                        while(p < q && nums[p] == nums[p-1]){
                            p++;
                        }
                        while(p < q && nums[q] == nums[q+1]){
                            q--;
                        }
                    }
                }
            }
        }
        return result;

    }

    public static void main(String[] args) {
        int [] nums = {1,0,-1,0,-2,2};
        int target = 0;
        System.out.println(fourSum(nums, target));
    }
}
