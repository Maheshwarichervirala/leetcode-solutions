class Solution {
    public String resultingString(String s) {
        StringBuilder result = new StringBuilder();
        
        for (char current : s.toCharArray()) {
            int len = result.length();
            
            if (len > 0) {
                char last = result.charAt(len - 1);
                int diff = Math.abs(current - last);
                
                if (diff == 1 || diff == 25) {
                    result.deleteCharAt(len - 1);
                    continue;
                }
            }
            
            result.append(current);
        }
        
        return result.toString();
    }
}
