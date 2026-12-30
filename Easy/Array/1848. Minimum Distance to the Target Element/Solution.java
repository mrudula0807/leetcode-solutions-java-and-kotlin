class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        
        int minDistance = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                if(i == start){
                    return 0;
                }
                
                minDistance = Math.min(minDistance, Math.abs(i - start));
            }
        }

        return minDistance;
    }
}
