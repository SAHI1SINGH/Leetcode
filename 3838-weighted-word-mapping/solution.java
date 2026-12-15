// 2 ms | 46.1 MB
class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        int n = words.length;
        StringBuilder result =new StringBuilder();
        for(int i =0;i<n;i++){
            int sum =0;
            for(int j=0;j<words[i].length();j++){
                char c = words[i].charAt(j);
                sum+=weights[c-'a'];
            }
            char mapped = (char)('z'-(sum%26));
            result.append(mapped);

        }
        return result.toString();
    }
}