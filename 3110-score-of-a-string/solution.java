// 1 ms | 42.8 MB
class Solution {
    public int scoreOfString(String s) {
        int total =0;
        int value=0;
        for(int i=1;i<s.length();i++){
            int sum =Math.abs( (int)s.charAt(i-1)-(int)s.charAt(i));
            value+=sum;
        }
        total+=value;
        return total;
        
    }
}