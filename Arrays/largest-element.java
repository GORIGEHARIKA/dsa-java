//problem:largest element in array
//approach:Linear traversal
//time complexity:O(n)
//space complexity:O(1)

class Solution {
    public int largestElement(int[] nums) {
        int n=nums.length;
        int max=nums[0];
    for(int i=0;i<n;i++)
    {
     if(nums[i]>m)
     {
        m=nums[i];
     }
    }
    return m;
    }
}
