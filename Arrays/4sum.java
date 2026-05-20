//problem:4sum
//approach:
//sort the array
//fix two elements nums[i] and nums[j]
//for other two elements use two pointers left starts from j+1 and right from end of array
//add nums[i],nums[j],nums[left],nums[right] 
//if the result is less than the target increment the left
//greater than the target decrement the right
//equals to target then add 4 elements to the list 
//skip duplicates

//TC:O(n^3)
//SC:O(1)

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> li=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-3;i++)
        {      if(i>0 && nums[i]==nums[i-1])
            continue;
            for(int j=i+1;j<nums.length-2;j++){
            
              if(j>i+1 && nums[j]==nums[j-1])
                  continue;
                int left=j+1;
                int right=nums.length-1;
                while(left<right)
                {
                     long n=(long)nums[i]+nums[j]+nums[left]+nums[right];
                    if(n<target)
                    left++;
                    else if(n>target)
                    right--;
                    else
                    {
                        li.add(Arrays.asList(nums[i],nums[j],nums[left],nums[right]));
                        left++;
                        right--;
                        while(left<right && nums[left-1]==nums[left]){
                        left++;}
                        while(left<right && nums[right]==nums[right+1]){
                        right--;}

                    
                    }

                }


            }
        }return li;
        
    }
}
