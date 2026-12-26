class Solution {
    fun sumOddLengthSubarrays(arr: IntArray): Int {
        
        val n = arr.size
        var total = 0

        for(i in arr.indices){
            val count = (i + 1) * (n - i)
            val oddCount = (count + 1) / 2

            total += arr[i] * oddCount
        }

        return total
    }
}
