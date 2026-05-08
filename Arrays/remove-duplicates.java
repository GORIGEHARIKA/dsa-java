//problem:remove duplicates from array

//approach:
//use two pointers i,j 
//i for unique elements
//j traverse the array
//if nums[i] is not equals to nums[j]
//increment i and keep nums[j] in nums[i]

//TC:O(n)
//SC:O(1)

class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int c=0;
        int i=0;
        for(int j=1;j<n;j++)
        {
            if(nums[i]!=nums[j]){
                i++;
            nums[i]=nums[j];
        
            }
        }
        for(int k=0;k<=i;k++)
        {
            System.out.print("nums="+nums[i]);
        }
        return i+1;
    }}        
    
