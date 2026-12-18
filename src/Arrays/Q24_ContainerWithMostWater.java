package Arrays;

public class Q24_ContainerWithMostWater {
    static int maxArea(int[] height) {
        int ans = 0;
        int left = 0, right = height.length - 1;

        while(left < right){
            int width = right - left ;
            int ht = Math.min(height[left], height[right]);
            int area = width * ht;
            ans = Math.max(area, ans);

            if(height[left] < height[right] ){
                left++;
            } else{
                right--;
            }
        }

        return ans;

    }

    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }
}
