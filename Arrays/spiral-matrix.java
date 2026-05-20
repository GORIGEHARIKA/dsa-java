//problem:spiral matrix
//approach:
//Maintain 4 boundaries:
//      top, bottom, left, right
// Traverse:
//      left -> right
//      top -> bottom
//      right -> left
//      bottom -> top
//After every traversal,move the boundary inward
//Continue until boundaries cross
//
//TC:O(rows*cols)
//SC:O(1) {ignoring output array}

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> arr=new ArrayList<Integer>();
        int top=0;
        int bottom=matrix.length-1;
        int left=0;
        int right=matrix[0].length-1;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++)
            {
              arr.add(matrix[top][i]);
            }
            top++;
            for(int i=top;i<=bottom;i++)
            {
                arr.add(matrix[i][right]);
            }
            right--;
            if(top<=bottom)
            {
                for(int i=right;i>=left;i--)
                {
                    arr.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if(left<=right)
            {
                for(int i=bottom;i>=top;i--){
                    arr.add(matrix[i][left]);
                }
                left++;
            }
        }return arr;
        }}
