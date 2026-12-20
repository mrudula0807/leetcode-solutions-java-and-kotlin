class Solution {
    fun minStartValue(nums: IntArray): Int {
        
        var minPrefixSum = 0
        var sum = 0

        for(num in nums){
            sum += num
            minPrefixSum = minOf(minPrefixSum, sum)
        }

        return 1 - minPrefixSum
    }
}
