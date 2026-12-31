class Solution {
    public int[] numberOfLines(int[] widths, String s) {
        int count = 1;
        int sum = 0;
        for(char ch : s.toCharArray()){
            sum+=widths[ch-'a'];
            if(sum>100){
                count++;
                sum = widths[ch-'a'];
            }
        }
        return new int[]{count,sum};
    }
}