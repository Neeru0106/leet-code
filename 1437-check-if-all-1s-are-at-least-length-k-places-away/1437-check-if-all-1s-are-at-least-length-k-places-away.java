class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int count=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(count>0 && nums[i]==1){
                return false;
            }
            else if(nums[i]==1){
                count=k;
            } else{
                count--;
            }
        }
        return true;
    }
}