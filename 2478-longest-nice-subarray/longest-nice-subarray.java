class Solution {
    public int longestNiceSubarray(int[] nums) {
        int left=0;
        int ans=1;
        for(int right=0;right<nums.length;right++){
            for(int i=left;i<right;i++){
                if((nums[i]&nums[right])!=0){
                    left = i + 1;
                }
            }
            ans=Math.max(ans,right-left+1);
        }
            return ans;
    }
}