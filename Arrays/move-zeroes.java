//problem:move zeroes to end

//approach:
//use two pointers i and j
//j traverses the array
//i position for next non zero 
//if nums[j]!=0
// repalce nums[i] with nums[j]
//increment i
//after placing all non zeroes
//fill remaining positions with 0

//TC:O(n)
//SC:O(1)

class Solution {
    public void moveZeroes(int[] nums) {
        int i=0;
        for(int j=0;j<nums.length;j++)
        {
          if(nums[j]!=0)
          {
              nums[i]=nums[j];
              i++;                 
          }
        }
        while(i<nums.length)
        {
            nums[i]=0;
            i++;
        }}}

