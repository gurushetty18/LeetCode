class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            int len = sb.length();
            if (len > 0) {
                char top = sb.charAt(len - 1);
                int diff = Math.abs(c - top);
                
           
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(len - 1);
                    continue;
                }
            }
            sb.append(c);
        }
        
        return sb.toString();
    }
}