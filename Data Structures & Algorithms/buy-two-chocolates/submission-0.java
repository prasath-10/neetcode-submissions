class Solution {
    public int buyChoco(int[] prices, int money) {
        Arrays.sort(prices);
        int min1 = prices[0];
        int min2 = prices[1];
        int total =   money - min1 - min2;
        return  total >= 0 ? total : money; 
        
    }
}