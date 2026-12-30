class Solution {
    fun getMinDistance(nums: IntArray, target: Int, start: Int): Int {
        
        var minDistance = Int.MAX_VALUE

        for(i in nums.indices){
            if(nums[i] == target){
                if(i == start)return 0
                minDistance = minOf(minDistance, abs(i - start))
            }
        }

        return minDistance
    }
}
