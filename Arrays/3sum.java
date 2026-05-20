//problem:3sum
//approach:
//sort the array
//traverse the array 
//nums[i] is fixed and use two pointers left starts from i+1 and right from nums.length-1
//add nums[i],nums[left],nums[right]
//if the value is less than zero increment the left
//if the value is greater than zero decrement the right
//if the value is zero add the triplets to list
//increment the left and decrement the right
//skip duplicates

//TC:O(n^2)
//SC:O(1){ignoring the output}

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> li=new ArrayList<>();
        
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++)
        {   if(i>0 && nums[i-1]==nums[i])
        continue;
            int left=i+1;
            int right=nums.length-1;
            while(left<right){
               
                
                int n=nums[i]+nums[left]+nums[right];
                if(n<0)
                {
                    left++;
                }
                else if(n>0)
                {
                    right--;
                }
            else
                 {
                    li.add(Arrays.asList(nums[i],nums[left],nums[right]));
                 left++;
                 right--;
                 while(left<right && nums[left-1]==nums[left]){
                 left++;}
                  while(left < right && nums[right] == nums[right + 1]) {
                        right--;
            }}
        }}
        return li;
    }}

