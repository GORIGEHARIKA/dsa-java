//problem:set matrix zeroes
//approach:
//create two hashsets rowset and columnset
//traverse the matrix 
//if matrix element is 0 add its row index to rowset and column index to column set
//traverse the matrix again,if current row or column present in the sets then set that matrix element to zero


//TC:O(rows*cols)
//SC:O(rows+cols)

class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
    int cols = matrix[0].length;
    HashSet<Integer> rset=new HashSet<>();
    HashSet<Integer> cset=new HashSet<>();
    for(int i=0;i<rows;i++)
    {
        for(int j=0;j<cols;j++)
        {
            if(matrix[i][j]==0)
            {
                rset.add(i);
                cset.add(j);
            }
        }
    }
    for(int i=0;i<rows;i++)
    {
        for(int j=0;j<cols;j++)
        {
            if(rset.contains(i) || cset.contains(j))
            {
                matrix[i][j]=0;
            }}}
    }}

