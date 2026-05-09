//problem:find the number which occurs once
//approach:
//traverse the array
//calculate the XOR of array elements
//x^x=0 so same elements cancel 
//the single element is left 

//TC:O(n)
//SC:O(1)

class Solution {
    public int singleNumber(int[] nums) {
        int n=nums.length;
        int result=0;
        for(int i=0;i<n;i++)
        {
        result=result^nums[i];

        }return result;
    }}
