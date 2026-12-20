class Solution {
    fun kLengthApart(nums: IntArray, k: Int): Boolean {
        
        var distance = k

        for(i in nums.indices){

            if(nums[i] == 0){
                distance++
            } else {
                if(distance < k){
                    return false
                } else {
                    distance = 0
                }
            }
        }

        return true
    }
}
