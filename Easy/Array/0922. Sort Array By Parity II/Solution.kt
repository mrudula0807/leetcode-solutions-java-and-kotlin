class Solution {
    fun sortArrayByParityII(nums: IntArray): IntArray {
        
        var even = 0
        var odd = 1

        while(even < nums.size && odd < nums.size){

            if(nums[even] % 2 == 0){
                even += 2
            } else if(nums[odd] % 2 == 1){
                odd += 2
            } else {

                val temp = nums[even]
                nums[even] = nums[odd]
                nums[odd] = temp

                even += 2
                odd += 2
            }
        }

        return nums
    }
}
