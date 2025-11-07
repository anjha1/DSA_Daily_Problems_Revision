class Solution {
    public void moveZeroes(int[] nums) {
        int zcount=0;
        for(int k:nums){
            if(k==0) zcount++;
        }
        for(int i=0;i<zcount;i++){
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]==0){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;

                }
            }
            
        }
        
    }
}