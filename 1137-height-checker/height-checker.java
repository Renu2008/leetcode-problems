class Solution {
    public int heightChecker(int[] nums) {
        int n=nums.length;
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=nums[i];
        }
        int count=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=a[i]){
              count=count+1;
            }
        }
        return count;
    }
}