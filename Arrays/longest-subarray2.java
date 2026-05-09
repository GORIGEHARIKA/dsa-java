//problem:longet subarray with sum k (negative and positive numbers)
//approach:
//use hashmap 
//traverse the array
//calculate prefix sum
//store prefix sum and index in hashmap
//if sum and k are same subarray is found and  update maxlength with index+1
//if sum-k is exists in hashmap ,subarray is found with sum k
//calculate the current length and update max length
//store prefix sum if not present previously in hashmap

//TC:O(n)
//SC:O(n)

class Solution {
    public int longestSubarray(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        for(int i=0; i<nums.length; i++) {

            sum += nums[i];

            if(sum == k) {
                maxLen = i + 1;
            }

            if(map.containsKey(sum - k)) {
                int len = i - map.get(sum - k);
                maxLen = Math.max(maxLen, len);
            }

            if(!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        return maxLen;
    }
}
