class Solution {
    public int minMoves(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int largest=nums[n-1];
        int count=0;
        for(int i=0;i<n-1;i++){
            int ans=largest-nums[i];
            count+=ans;
        }
        return count;
    }
}