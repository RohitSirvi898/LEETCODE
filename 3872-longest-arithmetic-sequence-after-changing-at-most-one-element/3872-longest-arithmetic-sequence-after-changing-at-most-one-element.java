class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] L = new int[n];
        int[] R = new int[n];
        Arrays.fill(L, 2);
        Arrays.fill(R, 2);
        L[0] = 1;
        R[n - 1] = 1;

        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            }
        }

        int ans = 2;
        for (int i = 0; i < n - 1; i++) {
            ans = Math.max(ans, L[i] + 1);
        }
        for (int i = 1; i < n; i++) {
            ans = Math.max(ans, R[i] + 1);
        }

        for (int i = 1; i < n - 1; i++) {
            long diff = (long) nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                long d = diff / 2;
                int leftLen = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                int rightLen = (i <= n - 3 && (long) nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                ans = Math.max(ans, leftLen + rightLen + 1);
            }
        }

        return ans;
    }
}