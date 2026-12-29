class Solution {
    public int[] singleNumber(int[] nums) {
        int xor_s=0;
        for(int num: nums){
            xor_s^=num;
        }
        int mask=xor_s & (-xor_s);
        int grp1=0;
        int grp2=0;
        for(int num:nums){
            if((num & mask)!=0){
                grp1^=num;
            }else{
                grp2^=num;
            }
        }
        return new int[]{grp1,grp2};
    }
}