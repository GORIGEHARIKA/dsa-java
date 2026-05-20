//problem:majority element
//approach:
//use HashMap to store frequencies of array elements
//insert first element into the hashmap with count 1
//traverse the array from index 1
//if current element is already present in hashmap
//get its frequency and increment it by 1
//compare updated frequency with maximum frequency
//if updated frequency is greater
//update max frequency and store current element as answer
//if current element is not present in hashmap
//insert it into hashmap with count 1
//finally return the element having highest frequency


//TC:O(n)
//SC:O(n)

class Solution{
public int majorityElement(int[] nums) {
    HashMap<Integer,Integer> map=new HashMap<>();
    int y=nums[0];
    int x=0;
    map.put(nums[0],1);
    int maxlen=1;
    for(int i=1;i<nums.length;i++)
    {    
        if(map.containsKey(nums[i]))
        {
            x=map.get(nums[i]);
            map.put(nums[i],x+1);
            int nc=map.get(nums[i]);
            if(maxlen<nc)
            {
                maxlen=nc;
                y=nums[i];
            }
        }
        else
        {
            map.put(nums[i],1);
        }
    }
    return y;
}} 
