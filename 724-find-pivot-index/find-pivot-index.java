class Solution {
    public int pivotIndex(int[] nums) {
        int n=0;
        while(n<nums.length){
            int left=0;
            int right=0;
            for(int i=0;i<n;i++){
                left=left+nums[i];
            }
            for(int i=n+1;i<nums.length;i++){
                right=right+nums[i];
            }
            if(left==right){
                return n;
            }
            n++;
        }
        int sum=0;
        for(int i=1;i<nums.length;i++){
            sum=sum+nums[i];
        }
        if(sum==0){
            return 0;
        }
        return -1;
    }
}