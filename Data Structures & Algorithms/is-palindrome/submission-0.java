class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder cleaned = new StringBuilder();
        
        // Step 1: Build a clean, lowercase version of the string
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (Character.isLetterOrDigit(curr)) {
                cleaned.append(Character.toLowerCase(curr));
            }
        }
        
        // Step 2: Compare the clean string with its reversed self
        String normal = cleaned.toString();
        String reversed = cleaned.reverse().toString();
        
        return normal.equals(reversed);
    }
}