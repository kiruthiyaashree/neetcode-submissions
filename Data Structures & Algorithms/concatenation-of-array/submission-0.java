class Solution {
    public int[] getConcatenation(int[] nums) {
        int len = nums.length;
        nums = Arrays.copyOf(nums,len*2);
        for(int i=0;i<len;i++)
        {
            nums[i+len] = nums[i];
        }
        return nums;
    }
}