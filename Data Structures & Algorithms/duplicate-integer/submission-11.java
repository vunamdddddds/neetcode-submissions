class Solution {
    public boolean hasDuplicate(int[] nums) {
       Set<Integer> setlist = new HashSet<>();
      for(int var : nums){
if(!setlist.add(var)){
return true;
}
      }
       return false;
    }
}