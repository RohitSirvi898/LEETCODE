class AuthenticationManager {
    Map<String, Integer> map = new HashMap<>();
    int ttl;
    public AuthenticationManager(int timeToLive) {
        ttl = timeToLive;
    }
    
    public void generate(String tokenId, int currentTime) {
        map.put(tokenId, currentTime+ttl);
    }
    
    public void renew(String tokenId, int currentTime) {
        if(map.containsKey(tokenId) && map.get(tokenId)>currentTime) map.put(tokenId,currentTime+ttl);
    }
    
    public int countUnexpiredTokens(int currentTime) {
        int count = 0;
        for(int s: map.values()){
            if(currentTime<s) count++;
        }
        return count;
    }
}

/**
 * Your AuthenticationManager object will be instantiated and called as such:
 * AuthenticationManager obj = new AuthenticationManager(timeToLive);
 * obj.generate(tokenId,currentTime);
 * obj.renew(tokenId,currentTime);
 * int param_3 = obj.countUnexpiredTokens(currentTime);
 */