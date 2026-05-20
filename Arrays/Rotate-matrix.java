//problem : Rotate matrix by 90 degrees
//approach:
//transpose the matrix
//traverse the array again
//reverse every row
//matrix get rotated by 90 degrees
//TC:O(n*n)
//SC:O(1)

class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
   
        
        
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int t=matrix[i][j];
                  matrix[i][j]=matrix[j][i];
                  matrix[j][i]=t;
            
            }
            
        }
        
    for(int i=0;i<n;i++)
        {
            int left=0;
            int right=n-1;
            while(left<right)
            {
                int t=matrix[i][left];
                matrix[i][left]=matrix[i][right];
                matrix[i][right]=t;
                left++;
                right--;
            }}
}}
    

