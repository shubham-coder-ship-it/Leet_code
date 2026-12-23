class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        for (int i = 0; i < 26; i++) {
            lastSeen[i] = -1;
        }
        
        long totalAppeal = 0;
        
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            long leftChoices = i - lastSeen[c];
            long rightChoices = n - i;
            totalAppeal += leftChoices * rightChoices;
            lastSeen[c] = i;
        }
        
        return totalAppeal;
    }
}
