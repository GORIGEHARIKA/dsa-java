//problem:Rearrange array elements by sign
//approach:
//create a new array
//start positive index from 0 (stores +ve elements)
//start negative index from 1(stores -ve elements)
//traverse the array
//if the element is positive store in positive index
//if the element is negative store in negative index
//return the result array

//TC:O(n)
//SC:O(1){ignoring the answer array}

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[] res=new int[n];
        int pos=0;
        int neg=1; 
        for(int i=0;i<n;i++)
        {
            if(nums[i]>0)
            {
                res[pos]=nums[i];
                pos+=2;

            }
            else
            {
                res[neg]=nums[i];
                neg+=2;
            }
        }
        return res;
    }}
