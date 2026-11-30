class Solution {
    public String maximumOddBinaryNumber(String s) {
        StringBuilder sb = new StringBuilder();
        int one = 0;
        int zero = 0;
        for(int i = 0 ; i < s.length() ; i++)
        {
            if(s.charAt(i) == '1'){
                one++;
            }
            else{
                zero++;
            }
        }
        int ONE = one - 1;
        while(ONE > 0){
            sb.append(1);
            ONE--;
        }
        while(zero > 0){
            sb.append(0);
            zero--;
        }
        sb.append(1);
        return sb.toString();
        
    }
}