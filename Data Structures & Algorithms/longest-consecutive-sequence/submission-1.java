


class Solution {
    public int longestConsecutive(int[] nums) {
        int max=0;
        HashSet<Integer> nums_Arr = new HashSet<>();
        for(int i=0; i<nums.length; i++)
        {
            nums_Arr.add(nums[i]);
        }
        for(int num:nums_Arr)
        {
            int count =1;
            int inc= num+1;
            if(nums_Arr.contains(num-1))
            {
                continue;
            }
            while(nums_Arr.contains(inc))
            {
                count++;
                inc++;
            }

            if(max<count)
                max=count;
        }

        return max;
    }
}

