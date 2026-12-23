import java.util.Arrays;

class Solution {
    long[] memo;
    int[] lastSeen;

    // Returns the sum of appeal of all substrings ENDING at index i
    long solve(int i, String s) {
        if (i < 0) return 0;
        if (memo[i] != -1) return memo[i];

        int ch = s.charAt(i) - 'a';
        // Every substring ending at i gets +1 appeal from s[i] ONLY if
        // s[i] wasn't already present after its last occurrence.
        long appealEndingHere = solve(i - 1, s) + (i - lastSeen[ch]);

        // Update last seen index AFTER computing contribution
        lastSeen[ch] = i;

        return memo[i] = appealEndingHere;
    }

    public long appealSum(String s) {
        int n = s.length();
        memo = new long[n];
        Arrays.fill(memo, -1);

        lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long total = 0;
        for (int i = 0; i < n; i++) {
            total += solve(i, s);
        }
        return total;
    }
}
