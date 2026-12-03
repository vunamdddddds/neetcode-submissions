class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] nums1 = new int[nums.length];
        
for (int i=0;i<nums.length;i++){
    int p=1; 
    for(int j=0;j<=i-1;j++){
        p*=nums[j];
    }
    for(int k=i+1;k<=nums.length-1;k++){
                p*=nums[k];
    }
    nums1[i]=p;
}

        return nums1 ;
    }
}  

