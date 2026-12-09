// 5 ms | 44.6 MB
class Solution {
    public int reverseDegree(String s) {
        Map<Character,Integer> map = new HashMap<>();
        int count=0;
        for(int i =26;i>=1;i--){
            map.put((char)('a'+(26-i)),i);
        }
         for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (map.containsKey(c)) {
                count += map.get(c) * (i + 1);
            }
        }
        return count;

    }
}