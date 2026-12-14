// leetcode  decode string
class Solution {
    public String decodeString(String s) {
        Stack<Integer> s1 = new Stack<>();
         Stack<Character> s2 = new Stack<>();
         int n= s.length();
         for(int i=0;i<n;i++){
            char ch=s.charAt(i);
           if (Character.isDigit(ch)) {

                int num = 0;

                while (i < n && Character.isDigit(s.charAt(i))) {
                    num = num*10+(s.charAt(i) - '0');
                    i++;
                }

                s1.push(num);
                i--;
           }
            else if (ch == ']') {

                StringBuilder sb = new StringBuilder();

                while (!s2.isEmpty() && s2.peek() != '[') {
                    sb.append(s2.pop());
                }

                sb.reverse();
                s2.pop(); 

                int rep = s1.pop();

                String temp= sb.toString();
                StringBuilder decoded = new StringBuilder();

                while (rep--> 0) {
                    decoded.append(temp);
                }

                for(char c : decoded.toString().toCharArray()) {
                    s2.push(c);
                }
            }
            else {
                s2.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!s2.isEmpty()) {
            ans.append(s2.pop());
        }

        return ans.reverse().toString();
    }
}