package leetcode.pureLogic;

import java.util.HashMap;
import java.util.Map;

/**
 * User : Shein G.A.{@reeeray}
 * Date : 10.12.2026
 **/
public class ReplaceElementsInAnArray_2295 {

    public static void main(String[] args) {

    }

    //Time O(n + m) and Space O(n)
    public int[] arrayChange(final int[] nums, final int[][] operations) {
        final Map<Integer, Integer> indexes = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            indexes.put(nums[i], i);
        }
        for(final int[] operation : operations) {
            final int index = indexes.get(operation[0]);
            indexes.remove(operation[0]);
            indexes.put(operation[1], index);
        }
        for(final Map.Entry<Integer, Integer> item : indexes.entrySet()) {
            nums[item.getValue()] = item.getKey();
        }
        return nums;
    }
}
