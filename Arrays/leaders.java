//problem:leaders in array
//approach:
//traverse the array from right
//if nums[i] is greater than the max value ,add the element to the list
//update the  max 
//leaders of the array are stored in the list 
//return the list

//TC:O(n)
//SC:O(n)

class Solution {
    public List<Integer> leaders(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        int n=nums.length;
        int max=Integer.MIN_VALUE;
       for(int i=n-1;i>=0;i--)
       {
        if(nums[i]>max){
        ans.add(nums[i]);
        max=nums[i];
        }
        
}Collections.reverse(ans);
return ans;
}}
