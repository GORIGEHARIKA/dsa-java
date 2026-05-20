//problem:sort colors(let 0,1,and2 represent colors red,white,blue)
//approach:
//use three pointers low,mid,high
//low stores 0's ,mid stores 1's and high stores 2's
//traverse the array until mid<=high
//if mid value is 0 swap low,mid and increment low,mid
//if mid value is 1  increment mid
//if mid value is 2 swap with high and decrement high

//TC:O(n)
//SC:O(1)

class Solution {
    public void sortColors(int[] nums) {
        int mid=0;
        int low=0;
        int high=nums.length-1;
        while(mid<=high){
        if(nums[mid]==0)
        {
            swap(nums,mid,low);
            mid++;
            low++;
        }
        else if(nums[mid]==1)
        {
            mid++;
        }
        else
        {
            swap(nums,mid,high);
            high--;
        }
    }}
    void swap(int[] nums,int a,int b)
        {
          
            int t=nums[a];
            nums[a]=nums[b];
            nums[b]=t;
        
        }
}

