//problem:find missing number in array
//approach:
//traverse the array
//calculate sum of array elements
//find sum of n natural numbers
//subtract array sum from sum of natural numbers
//the result is the missing number 

//TC:O(n)
//SC:O(1)

class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            sum=sum+nums[i];
        }
        
        int as=(n*(n+1))/2;
        int res=as-sum;
        return res;
    }

    }

