//problem:Linear Search

//approach:
//traverse the array
//if the target is found return the index
//else return -1

//TC:O(n)
//SC:O(1)

class Solution {
    public int linearSearch(int nums[], int target) {
        int n=nums.length;
        int re=-1;
        for (int i=0;i<n;i++)
        {
            if (nums[i]==target)
            {
                re=i;
                break;
            }
        
        }
        if(re<0)
        return -1;
        else
        return re;
		
    }
}
