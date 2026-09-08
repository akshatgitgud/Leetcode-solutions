class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int n=nums.length;
        int[] ans = new int[2];
        Arrays.sort(nums);
        int k=0;
        for(int i=1;i<n;i++){
            int j=i-1;
            if(nums[i]==nums[j]){
                ans[k]=nums[i];
                k++;
            }
        }

       return ans; 
    }
}