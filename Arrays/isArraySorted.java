//problem:check if array is sorted and rotated
/*approach:traverse the array and check if current element is greater then next element then increment the count ,in sorted and rotated array the count should be atmost 1,we use (i+1)%n to compare last element with first element*/
//time complexity:O(n)


class Solution {
    public boolean check(int[] nums) {
        int n=nums.length;
        int c=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>nums[(i+1)%n])
          
            c++;
            if(c>1)
            return false;
        
        }return true;
        
        
    }
}
