class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int L = Math.max(0, i - lights[i]);
                int R = Math.min(n - 1, i + lights[i]);
                diff[L]++;
                diff[R + 1]--;
            }
        }
        boolean[] covered = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            covered[i] = cur > 0;
        }

        int count = 0;
        for(int i=0;i<n;i++){
            if(!covered[i]){
                count++;
                i+=2;
            }
        }
        return count;
    }
}