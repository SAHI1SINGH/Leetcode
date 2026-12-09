// 2 ms | 43.2 MB
class Solution {
    public int reverseDegree(String s) {
        int count =0;
        for(int i =0;i<s.length();i++){
            char c = s.charAt(i);
            int value = 'z' - c +1;
            count+= value *(i+1);
        }
        return count;
    }
}