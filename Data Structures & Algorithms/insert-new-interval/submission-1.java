class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
       
        int  i = 0;
        int n = intervals.length;
        while(i < n && intervals[i][1] < newInterval[0]){
            ArrayList<Integer> temp = new ArrayList<>();
            temp.add(intervals[i][0]);
            temp.add(intervals[i][1]);
            ans.add(temp);
            i++;
        }
        while(i < n && intervals[i][0] <= newInterval[1]){
            
            newInterval[0] = Math.min(intervals[i][0] , newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1] , newInterval[1]);
            i++;
        }
        ArrayList<Integer> temp1= new ArrayList<>();
        temp1.add(newInterval[0]);
        temp1.add(newInterval[1]);
        ans.add(temp1);
        while(i < n){
             ArrayList<Integer> temp = new ArrayList<>();
            temp.add(intervals[i][0]);
            temp.add(intervals[i][1]);
            ans.add(temp);
            i++;
        }
       // System.out.println(ans);
        int [][] nums = new int[ans.size()][2];
        for(int k = 0 ; k < ans.size() ; k++)
        {
            for(int j = 0 ; j < 2 ; j++)
            {
                nums[k][j] = ans.get(k).get(j);
            }
        }
        return nums;
        
    }
}