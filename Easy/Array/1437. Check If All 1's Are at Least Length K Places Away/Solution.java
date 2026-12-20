class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        
        int distance = k;

        for(int i = 0; i < nums.length; i++){

            if(nums[i] == 0){
                distance++;
            } else {
                if(distance < k){
                    return false;
                } else {
                    distance = 0;
                }
            }
        }

        return true;
    }
}
