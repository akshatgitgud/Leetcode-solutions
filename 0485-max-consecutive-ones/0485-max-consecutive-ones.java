class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0,max=0,n=nums.length;
        for(int i=0;i<n;i++){
             if(nums[i]==1){
                count++;
            }
            if(nums[i]==0 || i==n-1){
               max = Math.max(max,count);
               count=0;
            }
        }
    return max;

    }
}
