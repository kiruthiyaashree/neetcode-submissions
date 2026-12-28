class Solution {
    public int[] getConcatenation(int[] nums) {
        int len = nums.length;
        int[] finalarray = new int[len*2];
        for(int i=0;i<len;i++)
        {
            int nextIndex = i+len;
            finalarray[i] = nums[i];
            finalarray[nextIndex] = nums[i];
        }
        return finalarray;
    }
}