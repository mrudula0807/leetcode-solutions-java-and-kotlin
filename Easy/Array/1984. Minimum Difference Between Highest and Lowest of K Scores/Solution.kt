class Solution {
    fun minimumDifference(nums: IntArray, k: Int): Int {
        
        nums.sort()

        var diff = Int.MAX_VALUE

        for(i in 0..nums.size - k){
            diff = minOf(diff, nums[i + k - 1] - nums[i])
        }

        return diff
    }
}
