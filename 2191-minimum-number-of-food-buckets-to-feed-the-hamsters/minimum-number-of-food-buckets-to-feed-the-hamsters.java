class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < n; ++i) {
            if (arr[i] == 'H') {
                // Try placing a bucket to the right first (i + 1)
                if (i + 1 < n && arr[i + 1] == '.') {
                    ans++;
                    i += 2; // Skip the next index as we placed a bucket there
                } 
                // Otherwise, try placing a bucket to the left (i - 1)
                else if (i > 0 && arr[i - 1] == '.') {
                    ans++;
                } 
                // If neither side is available, it's impossible
                else {
                    return -1;
                }
            }
        }
        return ans;
    }
}
