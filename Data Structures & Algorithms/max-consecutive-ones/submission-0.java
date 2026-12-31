class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max_consec=0;
        for(int i=0;i<nums.length;i++)
        {
            int count =0;
            while(i < nums.length && nums[i] ==1)
            {
                count++;
                i++;
            }
            if(count>max_consec)
            {
                max_consec=count;
            }
        }
        return max_consec;
    }
}