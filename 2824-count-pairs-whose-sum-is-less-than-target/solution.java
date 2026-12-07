// 4 ms | 43.6 MB
class Solution {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);
        int left =0;
        int count =0;
        int right = nums.size()-1;
        while(left<right){
            int sum = nums.get(left)+nums.get(right);
            if(sum <target){
                count+=right-left;
                left++;
            }else{
                right--;
            }
        }
        return count;
    }
}