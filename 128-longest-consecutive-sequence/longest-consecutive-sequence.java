import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> hashSet = new HashSet<>();
        int maxlength = 0;
        for (int num : nums) {
            hashSet.add(num);
        }

        for (int num : hashSet) {
            if (!hashSet.contains(num - 1)) {
                int count = 1;
                while (hashSet.contains(num + count)) {
                    count++;
                }
                maxlength = Math.max(maxlength, count);
            }
        }
        return maxlength;
        /* Arrays.sort(nums);
        int count = 1;
        int maxCount = 1;
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] - nums[i - 1] == 1) {
                count++;
            } else if (nums[i] == nums[i - 1]) {
                continue;
            } else {
                count = 1;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount; */
    }
}