class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer>map=new HashMap<>();
        int max=nums[0];
        int freq=1;
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i])+1);
                if(freq<map.get(nums[i])){ max=nums[i];
                freq=map.get(nums[i]);
                }
                continue;
            }
            map.put(nums[i], 1);
        }
        return max;
    }
}