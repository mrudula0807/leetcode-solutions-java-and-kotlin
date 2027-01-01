class Solution {
    fun findMiddleIndex(nums: IntArray): Int {
        
        var rightSum = nums.sum()
        var leftSum = 0

        for(i in nums.indices){

            rightSum -= nums[i]

            if(leftSum == rightSum){
                return i
            }

            leftSum += nums[i]
        }

        return -1
    }
}
