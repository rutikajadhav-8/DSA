package Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Q30_MergeIntervals {
    public static int[][] merge(int[][] intervals) {
        int n = intervals.length;

        //sort based on starting values
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0] , b[0]));

        List<int[]> ans = new ArrayList<>();

        for(int i = 0; i<n; i++){
            if(ans.isEmpty() || intervals[i][0] > ans.get(ans.size() - 1)[1]){
                ans.add(intervals[i]);
            } else{
                //overlap
                ans.get(ans.size() - 1)[1] = Math.max(ans.get(ans.size() - 1)[1], intervals[i][1]);
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    public static void main(String[] args) {
        int [][]intervals = {{1,3}, {2,6}, {8,10}, {15,18}};
        System.out.println(Arrays.deepToString(merge(intervals)));
    }

}
