class Solution {
    public boolean isSubsequence(String s, String t) {
        int idx = 0;
        for(int i= 0 ; i<t.length() ; i++){
            char ch = t.charAt(i);
            if(idx<s.length() && s.charAt(idx) == ch){
                idx++;
            }
        }

        return idx == s.length();
    }
}