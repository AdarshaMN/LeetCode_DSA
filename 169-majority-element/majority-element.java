class Solution {
    public int majorityElement(int[] nums) {

        int j = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                j = nums[i];
            }

            if (nums[i] == j) {
                count++;
            } else {
                count--;
            }
        }
        return j;
    }
}