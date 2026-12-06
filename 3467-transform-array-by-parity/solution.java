// 1 ms | 46.1 MB
class Solution {
    public int[] transformArray(int[] nums) {
       int n = nums.length;
       int[] result = new int[n];
       int zeroCount =0;
       for(int num :nums){
        if(num %2 ==0) zeroCount++;
       } 
       for(int i = zeroCount;i<n;i++){
        result[i]=1;
       }
       return result;
    }
}