class Solution {
    public int missingNumber(int[] nums) {
        int sol=0;
        for(int i=0;i<nums.length;i++){
            sol=sol^i;
            sol=sol^nums[i];
        }
        return sol^nums.length;
    }
}