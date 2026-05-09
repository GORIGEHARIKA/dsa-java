//problem:longest subarray with sum k (positive numbers)

//approach:
//use two pointers i and j
//j traverse the array and i is 0
//add elements to sum
//if sum exceeds the k 
//subtract nums[i] from sum until sum less than or equal to k
//if sum and k are same find length of sub array
//update max length

//TC:O(n)
//SC:O(1)

class Solution {
    public int longestSubarray(int[] nums, int k) {
      int n=nums.length;
      int i=0;
      int maxlen=0;
      int sum=0;
      for(int j=0;j<n;j++)
      {
        sum=sum+nums[j];
        while(i<=j && sum>k)
        {
            sum=sum-nums[i];
            i++;
        }
        if(sum==k)
        {
            maxlen=Math.max(maxlen,j-i+1);

        }
      }
      return maxlen;
    }


