// 2 ms | 44.1 MB
class Solution {
    public String reversePrefix(String s, int k) {
        char[] str = s.toCharArray();
        int left = 0;
        int right = k - 1;
        while (left < right) {

            char temp = str[left];
            str[left] = str[right];
            str[right] =temp;
            left++;
            right--;
        }
        return new String(str);
    }
}