class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            int len = sb.length();
            
            if (len > 0 && isConsecutive(sb.charAt(len - 1), curr)) {
                sb.deleteCharAt(len - 1);
            } else {
                sb.append(curr);
            }
        }
        
        return sb.toString();
    }
    
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}
