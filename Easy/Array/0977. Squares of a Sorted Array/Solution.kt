class Solution {
    fun sortedSquares(nums: IntArray): IntArray {
        
        var left = 0
        var right = nums.size - 1

        val res = IntArray(nums.size)

        for(i in nums.size - 1 downTo 0){

            val leftSq = nums[left] * nums[left]
            val rightSq = nums[right] * nums[right]

            if(leftSq > rightSq){
                res[i] = leftSq
                left++
            } else {
                res[i] = rightSq
                right--
            }
        }

        return res
    }
}
