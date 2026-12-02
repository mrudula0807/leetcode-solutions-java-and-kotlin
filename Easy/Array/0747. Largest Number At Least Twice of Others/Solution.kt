class Solution {
    fun dominantIndex(nums: IntArray): Int {
        
        var max = -1
        var maxIndex = -1

        for(i in nums.indices){
            if(nums[i] > max){
                max = nums[i]
                maxIndex = i
            }
        }

        for(num in nums){
            if(max == num){
                continue
            }

            if(max < 2 * num){
                return -1
            }
        }

        return maxIndex
    }
}
