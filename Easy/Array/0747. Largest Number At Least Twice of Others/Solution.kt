class Solution {
    fun dominantIndex(nums: IntArray): Int {
        
        var max = -1
        var secondMax = -1
        var maxIndex = -1

        for(i in nums.indices){
            if(nums[i] > max){
                secondMax = max
                max = nums[i]
                maxIndex = i
            } else if(nums[i] > secondMax){
                secondMax = nums[i]
            }
        }

        return if(max >= 2 * secondMax) maxIndex else -1
    }
}
