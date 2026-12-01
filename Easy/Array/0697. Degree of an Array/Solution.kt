class Solution {
    fun findShortestSubArray(nums: IntArray): Int {
        
        val map = hashMapOf<Int, IntArray>()

        var degree = 0
        var minLength = Int.MAX_VALUE

        for(i in nums.indices){
            val num = nums[i]

            val data = map.getOrPut(num) { intArrayOf(0, i, i) }
            data[0]++
            data[2] = i
            
            val freq = data[0]

            if(freq > degree){
                degree = freq
                minLength = data[2] - data[1] + 1
            } else if(freq == degree){
                minLength = minOf(minLength, data[2] - data[1] + 1)
            }
        }

        return minLength
    }
}
