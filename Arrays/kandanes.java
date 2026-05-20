//problem:Maximum subarray
//approach:
//store nums[0] in sum,curr
//traverse the array from 1st index
//compare nums[i] and curr+nums[i] store the max value in curr
//compare sum,curr ,store the max value in sum 
//return the sum

//TC:O(n)
//SC:O(1)

class Solution {
    public int maxSubArray(int[] nums) {
        int sum=nums[0];
        int cur=nums[0];
    
        for(int i=1;i<nums.length;i++)
        {
            cur=Math.max(nums[i],cur+nums[i]);
            sum=Math.max(cur,sum);

}return sum;}}
