///leetcode 1844 replace all char with number
class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<s.length();i++){
        if( Character.isLetter(s.charAt(i))) sb.append(s.charAt(i));
        else {
            char prev=s.charAt(i-1);
             int shift = s.charAt(i)-'0';
                sb.append((char)(prev+shift));
        }
        }
        return sb.toString();
    }
}