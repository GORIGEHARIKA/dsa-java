//problem:maximum consecutive ones
//approach:
//traverse the array
//if nums[i] is 1 increment the count
//update with max count
//if nums[i] is 0 reset count to 0

//TC:O(n)
//SC:O(1)

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int m=0;
        int count=0;
        for(int i=0;i<n;i++)
        {
            
        if(nums[i]==1)
            {
                count++;
                m=Math.max(m,count);
            }
            else
            {
                count=0;
            }
        }return m;
        
    }
}
