//problem:best time to buy and sell stock
//approach:
//traverse the array
//find min element in the array
//profit is nums[i]-min
//for maxprofit update profit to maxprofit
//return the maxprofit

//TC:O(n)
//SC:O(1)

class Solution {
    public int maxProfit(int[] nums) {
       int minp=nums[0];
       int profit=0;
       for(int i=0;i<nums.length;i++)
       {
        minp=Math.min(minp,nums[i]);
        profit=Math.max(profit,nums[i]-minp);
       }return profit;
}}
