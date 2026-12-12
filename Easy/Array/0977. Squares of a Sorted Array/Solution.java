class Solution {
    public int[] sortedSquares(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        int[] res = new int[nums.length];

        for(int i = nums.length - 1; i >= 0; i--){

            int leftSq = nums[left] * nums[left];
            int rightSq = nums[right] * nums[right];

            if(leftSq > rightSq){
                res[i] = leftSq;
                left++;
            } else {
                res[i] = rightSq;
                right--;
            }
        }
        
        return res;
    }
}
