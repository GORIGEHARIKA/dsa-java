//problem:Two sum 
//approach:
//use hashmap
//traverse the array 
//for every element,if target-nums[i] is present in the hashmap return the indeces
//otherwise put nums[i] and its index in the hashmap
//TC:O(n)
//SC:O(n)

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int x=0;
        for (int i=0;i<nums.length;i++)
        {
        int n=target-nums[i];
        if(map.containsKey(n))
        {
            x=map.get(n);
            return new int[]{x, i};
        
        }
        else{
            map.put(nums[i],i);
        

        }}
    
        return new int[]{};
    }}

