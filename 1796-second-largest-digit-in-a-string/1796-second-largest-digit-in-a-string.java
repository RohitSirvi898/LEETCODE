class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secmax = -1;
        for(char ch : s.toCharArray()){
            int num = ch-'0';
            if(num>=0 && num<10){
                if(num==max) continue;
                else if(num>max){
                    secmax = max;
                    max = num;
                }
                else if(num>secmax) secmax = num;
            }
        }
        return secmax;
    }
}