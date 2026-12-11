class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] matchIdx = new int[n];
        int j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                matchIdx[i] = j;
                j--;
            } else {
                matchIdx[i] = -1;
            }
        }

        if (matchIdx[0] != -1) {
            return true;
        }

        int p = 0;
        for (int i = 0; i < n; i++) {
            int suffixStart = (i + 1 < n) ? matchIdx[i + 1] : m;
        
            if (suffixStart != -1 && p <= suffixStart - 1) {
                return true;
            }

            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p < m) {
                p++;
            } else {
                break;
            }
        }

        return false;
    }
}