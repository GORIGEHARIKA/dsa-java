//problem:rotate array right by k positions

//approach:
//reverse the entire array
//reverse first k elements
//reverse remaining elements(n-k)

//TC:O(n)
//SC:O(1)
class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
        for(int i=0;i<n;i++)
        {
            System.out.print(nums[i]);
        }}
        void reverse(int[] nums,int i,int j)
        {   while(i<j){
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            i++;
            j--;
        }}
    
}
