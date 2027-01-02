class Solution {
    public int countCollisions(String directions) {
        int Rcount = 0;
        int ans = 0;
        boolean stone = false;
        for(char ch : directions.toCharArray()){
            if (ch == 'R') {
                Rcount++;
            } else if (ch == 'L' && Rcount > 0) {
                ans += 2 + (Rcount - 1);
                Rcount = 0;
                stone = true;
            } else if (ch == 'L' && stone) {
                ans++;
            } else if (ch == 'S') {
                ans += Rcount;
                Rcount = 0;
                stone = true;
            }
        }
        return ans;
    }
}