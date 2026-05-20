//problem:next permutation
//approach:
//traverse the array from right
//check the break point of ascending order
//store that element in index
//if there is no break point reverse the array 
//else traverse the array from right ,if nums[i] is greater than the index element swap index element and nums[i]
//reverse index+1 to end of the array
//return the array

//TC:O(n)
//SC:O(1)

class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int ind=-1;
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<nums[i+1]){
            ind=i;
            break;
            }
            
        }
        if(ind==-1){
        rev(nums,0,n-1);}
        else
        {
        for(int i=n-1;i>=0;i--)
        {
            if(nums[i]>nums[ind]){
            swap(nums,i,ind);
            break;}
        }
        rev(nums,ind+1,n-1);

        }
        
        for(int i=0;i<n;i++){
        System.out.println(nums[i]);}
    }
    void rev(int[] nums,int i,int j){
        while(i<j){
        int t=nums[i];
        nums[i]=nums[j];
        nums[j]=t;
        i++;
        j--;
    }}
    void swap(int[] nums,int i,int j)
    {int t=nums[i];
        nums[i]=nums[j];
        nums[j]=t;
        i++;
        j--;}
        
}
