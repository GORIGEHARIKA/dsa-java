//problem:Longest consecutive sequence in the array
//approach:
//add array elements to hashset
//traverse the set 
//if set not contains nums[i]-1 i.e that may be the starting of the sequence
//check for the nums[i]+1 continue this until the sequence stops
//increment the count
//update the count to the max
//return the count

//TC:O(n)
//SC:O(n)

class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int maxc=0;
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        for(int num:set)
        {   
            if(!set.contains(num-1)){
            int curr=num;
            int c=1;
            while(set.contains(curr+1))
                {
                curr++;
                c++;
                }
                maxc=Math.max(maxc,c);
                
                
                
            }}return maxc;
        }}



