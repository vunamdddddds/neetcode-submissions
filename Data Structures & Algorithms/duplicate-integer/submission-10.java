class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> maplist=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(maplist.containsKey(nums[i])){
                return true;
            }
            maplist.put(nums[i],nums[i]);
            
        }
        return false;
    }
}