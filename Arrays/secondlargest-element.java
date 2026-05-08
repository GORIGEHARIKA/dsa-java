//problem:second largest element in array
//approach:linear traversal
//time complexity:O(n)

class Solution {
    public int secondLargestElement(int[] nums) {
        int n=nums.length;
        int l=0;
        int sl=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>l)
            {
             sl=l;
             l=nums[i];
            }
            else if(nums[i]>sl && nums[i]!=l)
            {
                sl=nums[i];
            }
        }
        if(sl==0)
        return -1;
        else
        return sl;
    }}
    
