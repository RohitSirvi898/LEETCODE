class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;
        for(String str : words){
            int i = 0;
            while(i<str.length()){
                if(j>=s.length() || str.charAt(i++)!=s.charAt(j++)){
                    return false;
                }
            }
            if(j==s.length()) return true;
        }
        return false;
    }
}