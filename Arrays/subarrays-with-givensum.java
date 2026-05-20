//problem:count subarrays with given sum
//approach:
//Use prefix sum technique
//Store prefix sums and their frequency in a HashMap
//Traverse array and keep adding elements to sum
//Check if (sum - k) exists in map
//if exists, then subarray with sum k is found
//Add its frequency to count
//Store current prefix sum in map

//TC:O(n)
//SC:O(n)

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
    
        int sum=0;
        int c=0;
        map.put(0,1);
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            if(map.containsKey(sum-k))
            {
                c+=map.get(sum-k);
            }
        
            if(map.containsKey(sum))
            {
                int x=map.get(sum);
                map.put(sum,x+1);
            }
            else
            {
                map.put(sum,1);
            }}
            return c;}}
           
