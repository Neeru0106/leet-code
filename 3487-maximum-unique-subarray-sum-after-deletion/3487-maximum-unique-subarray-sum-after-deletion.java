class Solution {
    public int maxSum(int[] nums) {
        int n=nums.length;
        boolean[] freq=new boolean[201];
        int sum=0;
        boolean check=false;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(!freq[nums[i]+100] && nums[i]>0){
                freq[nums[i]+100]=true;
                sum+=nums[i];
                check=true;
            }
            max=Math.max(max,nums[i]);
        }
        if(check){
            return sum;
        }
        return max;
    }
}