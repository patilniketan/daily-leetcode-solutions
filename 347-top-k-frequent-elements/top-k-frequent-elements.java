class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer>map=new HashMap<>();
        for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        int p=0;
        int[] result = new int[k];
        for(int i=nums.length; i>0;i--){
            if(p==k) break;
            for (int key : map.keySet()) {
                if (map.get(key) == i) {
                    result[p] = key;
                    p++;
                }
        }
        }
        return result;
    }
}
