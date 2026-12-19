// 1 ms | 42.9 MB
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words[i].length(); j++) {
                if (index == s.length() || words[i].charAt(j) != s.charAt(index))
                    return false;
                index++;
            }
            if (index == s.length())
            return true;
        }
        
        return false;
    }
}