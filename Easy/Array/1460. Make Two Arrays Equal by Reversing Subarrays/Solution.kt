class Solution {
    fun canBeEqual(target: IntArray, arr: IntArray): Boolean {
        
        val freq = IntArray(1001)

        for(num in target){
            freq[num]++
        }

        for(num in arr){
            freq[num]--
        }

        for(count in freq){
            if(count != 0)
                return false
        }

        return true
    }
}
