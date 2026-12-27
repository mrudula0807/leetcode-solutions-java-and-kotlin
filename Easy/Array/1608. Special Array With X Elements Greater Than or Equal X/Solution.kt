class Solution {
    fun specialArray(nums: IntArray): Int {

        val n = nums.size
        val freq = IntArray(n + 1)

        for(num in nums){
            if(num >= n){
                freq[n]++
            } else {
                freq[num]++
            }
        }

        var count = 0

        for(x in n downTo 0){
            count += freq[x];

            if(count == x){
                return x
            }
        }

        return -1
    }
}
