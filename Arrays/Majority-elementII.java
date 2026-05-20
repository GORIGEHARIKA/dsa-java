//problem:Majority element II
//approach:
//sort the array
//if single element in array return it
//if two different elements in array return both 
//if two same elements in array return one element
//else
//traverse the array
//if the element doesnot exists previously then check if nums[i]==nums[i+1] then increment the count
//if the count>(n/3) add the current element to the list reset count to 1
//if nums[i]!=nums[i+1] reset count to 1
//return the list

//TC:O(n log n)
//SC:O(1){lgnore op }

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Arrays.sort(nums);
        List<Integer> li=new ArrayList<>();
        if(nums.length==1)
        {
            li.add(nums[0]);
            return li;
        }
       else if(nums.length==2 && nums[0]!=nums[1])
        {
            
            li.add(nums[0]);
            li.add(nums[1]);
            
            
            return li;
        }
        else if(nums.length==2 && nums[0]==nums[1])
        {
            
                li.add(nums[0]);
            
            return li;
        }
        else{
            int c=1;
        for(int i=0;i<nums.length-1;i++)
        {
            
            if(!li.contains(nums[i]))
            {
                
                
                    if(nums[i]==nums[i+1]){
                    c++;

                    if(c>(nums.length/3)){
                li.add(nums[i]);
                c=1;
                }}
                else
                {
                    c=1;
                }
            }
                
            
        }}Collections.reverse(li);
        return li;
        
    }
}


