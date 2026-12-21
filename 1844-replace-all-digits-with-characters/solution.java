// 1 ms | 42.3 MB
class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i =0;i<s.length();i++){
            if( i %2 ==0)
                sb.append(s.charAt(i));
            else{
                int shift = s.charAt(i)-'0';
                char ch = (char)(s.charAt(i-1)+shift);
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}