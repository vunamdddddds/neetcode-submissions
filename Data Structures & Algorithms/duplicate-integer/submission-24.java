class Solution {
    public boolean hasDuplicate(int[] nums) {
   for(int i=0;i<nums.length;i++){

for(int j=0;j<i-1;j++){
if(nums[j]==nums[i]){
return true;
}
}
for(int k=nums.length-1;k>i;k--){
if(nums[k]==nums[i]){
return true;
}
}
   }
   return false;
    }
}