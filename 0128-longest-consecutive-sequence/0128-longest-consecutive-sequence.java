class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(!map.containsKey(nums[i]))
            {
                map.put(nums[i],1);
            }
        }
        int count=0;
        int maxCount=0;
        for(int num:map.keySet())
        {
            if(!map.containsKey(num-1))
            {
                count=1;
                int current=num;

                while(map.containsKey(current+1))
                {
                    count++;
                    current++;

                }
                maxCount=Math.max(count,maxCount);

            }
        }
        return maxCount;
        
    }
}