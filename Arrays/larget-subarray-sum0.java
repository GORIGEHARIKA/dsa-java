//problem:largest subarray with sum 0
//approach:
//use hash map
//traverse the array 
//add elements to the sum
//if sum is 0 update its length to maxlength
//if sum exists in hashmap i.e there exists the subarray with sum 0
//calculate its length and update to maxlength
//else put sum,index in the map
//return the maxlength

//TC:O(n)
//SC:O(n)

class Solution {
    public int maxLen(int[] arr) {
        int n=arr.length;
        int maxl=0;
        int sum=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++)
        {   
            sum+=arr[i];
            if(sum==0)
            {
                maxl=Math.max(maxl,i+1);
            }
            else if(map.containsKey(sum))
            {
                int x=map.get(sum);
                maxl=Math.max(maxl,i-(x+1)+1);
            }
            else{
                map.put(sum,i);
            }

        }return maxl;
    }}
































     
