package leetcode.slidingWindow;

/**
 * User : Shein G.A.{@reeeray}
 * Date : 08.12.2026
 **/
public class MinimumAverageDifference_2256 {

    public static void main(String[] args) {

    }

    //Time O(n) and Space O(1)
    public static int minimumAverageDifference(final int[] nums) {
        long sum = 0;
        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        long resDiff = Long.MAX_VALUE;
        int res = -1;
        long prefixSum = 0;
        for(int i = 0; i < nums.length - 1; i++) {
            prefixSum += nums[i];
            sum -= nums[i];
            final long diff = Math.abs(prefixSum/(i + 1) - sum/Math.max(nums.length - i - 1, 1));
            if(diff < resDiff) {
                resDiff = diff;
                res = i;
            }
        }
        return res;
    }
}
