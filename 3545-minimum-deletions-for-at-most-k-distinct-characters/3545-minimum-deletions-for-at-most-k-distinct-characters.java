
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        int ans = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int remove = distinct - k;

        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                ans += freq[i];
                remove--;
            }
        }

        return ans;
    }
}
