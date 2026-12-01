class Solution {
    public int minimumLength(String s) {
        int total = 0;
        int [] fre = new int[26];
        for(int i = 0 ; i < s.length() ; i++)
        {
            fre[s.charAt(i) - 'a']++;
        }
        System.out.println(Arrays.toString(fre));
        for(int  i = 0 ; i < 26 ; i++)
        {
            if(fre[i] > 0){
                if(fre[i] % 2 ==0){
                    total  = total + 2;
                }
                else{
                    total = total + 1;
                }
            }
        }
        return total;

        
    }
}