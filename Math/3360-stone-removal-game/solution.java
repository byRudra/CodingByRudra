class Solution {
    public boolean canAliceWin(int n) {
        boolean isAlice = true;
        int k = 10;
        while(k > 0 && n >= k){
            n -= k;
            k--;
            isAlice = !isAlice;
        }
        return !isAlice;
    }
}