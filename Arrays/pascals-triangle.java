//problem:pascals triangle
//approach:
//create main list (li) to store all rows
//traverse the li 
//for every row create a new list (sli)
//first and last elements are always 1
//middle elements are sum of two elements from the previous row
//a(i,j)​=a(i−1,j−1)​+a(i−1,j)
//add current row to main list
//return the main list
//TC:O(n^2)
//SC:O(n^2)

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> li=new ArrayList<>();
        for(int i=0;i<numRows;i++)
        {
            List<Integer> sli=new ArrayList<>();
            for(int j=0;j<=i;j++)
            {    if(j==0 || j==i)
                sli.add(1);
            else{
                 sli.add(li.get(i-1).get(j-1)+li.get(i-1).get(j));}

            }
            li.add(sli);
        }return li;

        
    }
}
