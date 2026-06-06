class Solution {
    public boolean isAnagram(String s, String t) {
        int m=s.length();
        int n=t.length();
         if(m!=n){
            return false;
         }
        int[] charCounts=new int[26];
        for(int i=0;i<m;i++){
            charCounts[s.charAt(i)-'a']++;
            charCounts[t.charAt(i)-'a']--;
        }
        for(int count:charCounts){
            if(count!=0){
                return false;
            }
        }
        return true;
    }
}
