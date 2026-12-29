class Solution {
    fun minOperations(nums: IntArray): Int {
        
        var res = 0

        for(i in 1 until nums.size){
            if(nums[i] <= nums[i - 1]){
                val inc = nums[i - 1] - nums[i] + 1
                res += inc
                nums[i] += inc
            }
        }
        
        return res
    }
}
