class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] res = new int[n];
        if(k == 0) {
            return res;
        }

        int sum = 0;
        if(k > 0) {

            for(int i = 1; i <= k; i++) {
                sum += code[i % n];
            }
            res[0] = sum;
            for(int i = 1; i < n; i++) {
                sum -= code[i];
                sum += code[(i+k) % n];
                res[i] = sum;
            }
        } else {
            k = -k;
            for(int i = n - k; i < n; i++) {
                sum += code[i];
            }
            res[0] = sum;
            for(int i = 1; i < n; i++) {
                sum -= code[(i-k-1 +n) % n];
                sum += code[i - 1];
                res[i] = sum;
            }
        }

        return res;
    }
}