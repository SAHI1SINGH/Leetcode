// 1 ms | 42.7 MB
class Solution {
    public int scoreOfString(String s) {
        int value=0;
        for(int i=1;i<s.length();i++){
            int sum =Math.abs( (int)s.charAt(i-1)-(int)s.charAt(i));
            value+=sum;
        }
        return value;
        
    }
}