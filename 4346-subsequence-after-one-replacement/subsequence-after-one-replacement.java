class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                pref[i] = -1;
            }
        }
        
        if (pref[n - 1] != -1) {
            return true;
        }
        
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                suff[i] = -1;
            }
        }
        
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            if (i > 0 && left == -1) {
                continue;
            }
            
            int right = (i == n - 1) ? m : suff[i + 1];
            if (i < n - 1 && right == -1) {
                continue;
            }
            
            if (right - left > 1) {
                return true;
            }
        }
        
        return false;
    }
}
