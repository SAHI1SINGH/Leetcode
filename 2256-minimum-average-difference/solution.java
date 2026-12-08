// 8 ms | 92.2 MB
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long minDiff = Long.MAX_VALUE;
        long rightSum =0;
        int result =0;
        for(int num :nums){
            rightSum+=num;
        }
        long leftSum =0;
        for(int i=0;i<n;i++){
            leftSum += nums[i];
            rightSum -= nums[i];
            
            long leftAvg = leftSum/(i+1);
            long rightAvg =0;

            if( i !=n-1){
                rightAvg = rightSum/(n-i-1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if(diff < minDiff){
                minDiff = diff;
                result =i;
            }
        }
        return result;

    }
}