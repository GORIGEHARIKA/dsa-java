//problem:merge intervals
//approach:
//sort the intervals
//take first interval as current (start,end)
//traverse the remaining intervals
//if the overlapping occurs{intervals[i][0]<=end}
//merge them by updating the start and end
//else add the interval to list and start new interval

//TC:O(n log n)
//SC:O(n)

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        List<List<Integer>> li=new ArrayList<>();
        int n=intervals.length;
        int start=intervals[0][0];
        int end=intervals[0][1];
        for(int i=1;i<n;i++)
        {
            
                if(intervals[i][0]<=end)
                 {
                  
                    end=Math.max(end,intervals[i][1]);
                    
                 }
                 else{
                   li.add(Arrays.asList(start,end));

                    
                    start=intervals[i][0];
                    end=intervals[i][1];
                
                 }

                 
            
        } 
        
        li.add(Arrays.asList(start,end));
        
    
        
        int[][] res=new int[li.size()][];
    for(int i=0;i<li.size();i++)
    {   res[i]=new int[li.get(i).size()];
        for(int j=0;j<li.get(i).size();j++)
        {
            res[i][j]=li.get(i).get(j);
            
        }
    }return res;}}
