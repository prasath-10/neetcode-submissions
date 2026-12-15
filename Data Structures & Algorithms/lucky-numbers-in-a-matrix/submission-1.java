class Solution {
    public int[] luckyNumbers(int[][] matrix) {
        int  rol = matrix.length;
        int col = matrix[0].length;
        HashSet<Integer> sc = new HashSet<>();
        List<Integer> ans = new ArrayList<>();
        int min  = Integer.MAX_VALUE;
        for(int  i = 0 ; i < rol ; i++)
        {
               min =Integer.MAX_VALUE;
            for(int  j = 0 ; j < col ; j++)
            {
                min = Math.min(min , matrix[i][j]);
            }
            sc.add(min);
        }
        int max = 0;
        for(int  i = 0; i < col; i++)
        {
            max = 0;
            for(int j = 0 ; j < rol ; j++)
            {
                max = Math.max(max , matrix[j][i]);
            }
            if(sc.contains(max)){
                ans.add(max);
            }
        }
        int  [] nums = new int [ans.size()];
        for(int  i = 0 ; i < ans.size() ; i++)
        {
            nums[i] = ans.get(i);
        }
        return  nums;


    }
}
