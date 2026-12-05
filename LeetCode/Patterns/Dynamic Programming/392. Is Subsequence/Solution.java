class Solution {
    public boolean subsequence(int i,int j,String s,String t){
        if (i==s.length()){
            return true;
        }
        if (j==t.length()){
            return false;
        }
        if (s.charAt(i)==t.charAt(j)) {
            return subsequence(i+1,j+1,s,t);
        }
        return subsequence (i,j+1,s,t);
    }
    public boolean isSubsequence(String s, String t) {
        return subsequence(0,0,s,t);
    }
}