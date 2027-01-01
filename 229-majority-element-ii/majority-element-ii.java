class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        HashSet<Integer> set = new HashSet<>();
        Arrays.sort(nums);
        for(int num: nums) {
            int freq = 0;
            for(int value: nums) {
                if(value == num) {
                    freq++;
                }
            }
            if(freq > nums.length / 3) {
                set.add(num);
            }
        }
        return new ArrayList<>(set);
    }
}