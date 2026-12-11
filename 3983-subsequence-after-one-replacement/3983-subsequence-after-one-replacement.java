class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        final int INF = Integer.MAX_VALUE;

        // pre[i]: s[0..i-1] match karne ke baad t ka next free index
        int[] pre = new int[n + 1];
        java.util.Arrays.fill(pre, INF);
        pre[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) break;
            j++;
            pre[i + 1] = j;
        }

        // s already subsequence hai to bina replace kiye true
        if (pre[n] != INF) return true;

        // suf[i]: s[i..n-1] ko t ke end se match karne par starting index
        int[] suf = new int[n + 2];
        java.util.Arrays.fill(suf, -1);
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            suf[i] = j;
            j--;
        }

        // Har index i ko replace karke check karo
        for (int i = 0; i < n; i++) {
            if (pre[i] == INF) break;        // prefix hi match nahi hua
            if (suf[i + 1] == -1) continue;  // suffix match nahi hua
            if (pre[i] < suf[i + 1]) return true;
        }
        return false;
    }
}