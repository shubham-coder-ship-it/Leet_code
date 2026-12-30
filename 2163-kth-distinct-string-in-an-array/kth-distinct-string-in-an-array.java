class Solution {
    public String kthDistinct(String[] arr, int k) {
        java.util.Map<String, Integer> countMap = new java.util.HashMap<>();
        
        for (String str : arr) {
            countMap.put(str, countMap.getOrDefault(str, 0) + 1);
        }
        
        for (String str : arr) {
            if (countMap.get(str) == 1) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }
        
        return "";
    }
}